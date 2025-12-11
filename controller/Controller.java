package controller;

import model.state.ProgramState;
import exceptions.MyException;

public interface Controller {
    void allSteps() throws MyException;
    void addProgram(ProgramState program);
}