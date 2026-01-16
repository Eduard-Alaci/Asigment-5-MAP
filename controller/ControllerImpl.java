package controller;

import model.state.ProgramState;
import model.value.RefValue;
import model.value.Value;
import repository.Repository;
import exceptions.MyException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class ControllerImpl implements Controller {
    private final Repository repository;
    private ExecutorService executor;

    public ControllerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public void addProgram(ProgramState program) {
        repository.addProgram(program);
    }

    private Map<Integer, Value> safeGarbageCollector(List<Integer> symTableAddr, Map<Integer, Value> heap) {
        List<Integer> referencedAddresses = new ArrayList<>(symTableAddr);
        boolean change = true;
        while (change) {
            change = false;
            List<Integer> newReferences = heap.entrySet().stream()
                    .filter(e -> referencedAddresses.contains(e.getKey()))
                    .filter(e -> e.getValue() instanceof RefValue)
                    .map(e -> ((RefValue) e.getValue()).getAddr())
                    .filter(addr -> !referencedAddresses.contains(addr))
                    .collect(Collectors.toList());

            if (!newReferences.isEmpty()) {
                referencedAddresses.addAll(newReferences);
                change = true;
            }
        }
        return heap.entrySet().stream()
                .filter(e -> referencedAddresses.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    private List<Integer> getAddrFromSymTable(Collection<Value> symTableValues) {
        return symTableValues.stream()
                .filter(v -> v instanceof RefValue)
                .map(v -> ((RefValue) v).getAddr())
                .collect(Collectors.toList());
    }

    private List<ProgramState> removeCompletedPrg(List<ProgramState> inPrgList) {
        return inPrgList.stream()
                .filter(ProgramState::isNotCompleted)
                .collect(Collectors.toList());
    }

    private void oneStepForAllPrg(List<ProgramState> prgList) throws InterruptedException {
        prgList.forEach(prg -> {
            try {

                repository.logProgramStateExecution(prg);
                System.out.println(prg);
            } catch (MyException e) {
                System.out.println(e.getMessage());
            }
        });

        List<Callable<ProgramState>> callList = prgList.stream()
                .map((ProgramState p) -> (Callable<ProgramState>) (p::oneStep))
                .collect(Collectors.toList());

        List<ProgramState> newPrgList = executor.invokeAll(callList).stream()
                .map(future -> {
                    try {
                        return future.get();
                    } catch (Exception e) {
                        System.out.println("Execution Error: " + e.getMessage());
                        return null;
                    }
                })
                .filter(p -> p != null)
                .collect(Collectors.toList());

        prgList.addAll(newPrgList);

//        prgList.forEach(prg -> {
//            try {
//
//                repository.logProgramStateExecution(prg);
//                System.out.println(prg);
//            } catch (MyException e) {
//                System.out.println(e.getMessage());
//            }
//        });

        repository.setPrgList(prgList);
    }

    @Override
    public void allSteps() throws MyException {
        executor = Executors.newFixedThreadPool(2);
        List<ProgramState> prgList = removeCompletedPrg(repository.getPrgList());
        while (!prgList.isEmpty()) {
            List<Integer> allSymTableAddresses = prgList.stream()
                    .flatMap(p -> getAddrFromSymTable(p.symbolTable().getContent().values()).stream())
                    .collect(Collectors .toList());

            if (!prgList.isEmpty()) {
                prgList.get(0).heap().setContent(
                        safeGarbageCollector(allSymTableAddresses, prgList.get(0).heap().getContent())
                );
            }

            try {
                oneStepForAllPrg(prgList);

            } catch (InterruptedException e) {
                throw new MyException("Concurrent execution interrupted: " + e.getMessage());
            }

            prgList = removeCompletedPrg(repository.getPrgList());
        }
        executor.shutdownNow();
        repository.setPrgList(prgList);
    }
}