package repository;

import model.state.ProgramState;
import exceptions.MyException;
import java.util.List;

public interface Repository {
    List<ProgramState> getPrgList();
    void setPrgList(List<ProgramState> prgList);
    void addProgram(ProgramState program);
    void logProgramStateExecution(ProgramState programState) throws MyException;
}