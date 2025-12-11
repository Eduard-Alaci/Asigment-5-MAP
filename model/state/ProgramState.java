package model.state;

import model.statement.Statement;
import exceptions.MyException;

public class ProgramState {
    private final ExecutionStack executionStack;
    private final SymbolTable symbolTable;
    private final Out out;
    private final FileTable fileTable;
    private final Heap heap;
    private final int id;
    private static int lastId = 0;

    public ProgramState(ExecutionStack executionStack, SymbolTable symbolTable, Out out, FileTable fileTable, Heap heap, Statement originalProgram) {
        this.executionStack = executionStack;
        this.symbolTable = symbolTable;
        this.out = out;
        this.fileTable = fileTable;
        this.heap = heap;
        this.id = getNextId();
        if (originalProgram != null) {
            this.executionStack.push(originalProgram);
        }
    }

    private static synchronized int getNextId() {
        return ++lastId;
    }

    public int getId() {
        return id;
    }

    public ExecutionStack executionStack() {
        return executionStack;
    }

    public SymbolTable symbolTable() {
        return symbolTable;
    }

    public Out out() {
        return out;
    }

    public FileTable fileTable() {
        return fileTable;
    }

    public Heap heap() {
        return heap;
    }

    public boolean isNotCompleted() {
        return !executionStack.isEmpty();
    }

    public ProgramState oneStep() throws MyException {
        if (executionStack.isEmpty()) {
            throw new MyException("Program state stack is empty");
        }
        Statement crtStmt = executionStack.pop();
        return crtStmt.execute(this);
    }

    @Override
    public String toString() {
        return "Id: " + id + "\nExeStack: " + executionStack + "\nSymTable: " + symbolTable + "\nOut: " + out + "\nFileTable: " + fileTable + "\nHeap: " + heap + "\n";
    }
}