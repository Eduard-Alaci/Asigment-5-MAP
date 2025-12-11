package repository;

import model.state.ProgramState;
import exceptions.MyException;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class RepositoryImpl implements Repository {
    private List<ProgramState> programStates;
    private final String logFilePath;

    public RepositoryImpl(String logFilePath) {
        this.programStates = new ArrayList<>();
        this.logFilePath = logFilePath;
    }

    @Override
    public List<ProgramState> getPrgList() {
        return programStates;
    }

    @Override
    public void setPrgList(List<ProgramState> prgList) {
        this.programStates = prgList;
    }

    @Override
    public void addProgram(ProgramState program) {
        programStates.add(program);
    }

    @Override
    public void logProgramStateExecution(ProgramState programState) throws MyException {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {
            pw.println(programState);
            pw.println("-------------------------------------------------------------------");
        } catch (IOException e) {
            throw new MyException("Error writing log: " + e.getMessage());
        }
    }
}