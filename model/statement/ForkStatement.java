package model.statement;

import model.state.ProgramState;
import model.state.StackExecutionStack;

public class ForkStatement implements Statement {
    private final Statement statement;

    public ForkStatement(Statement statement) {
        this.statement = statement;
    }

    @Override
    public ProgramState execute(ProgramState state) {
        return new ProgramState(
                new StackExecutionStack(),
                state.symbolTable().deepCopy(),
                state.out(),
                state.fileTable(),
                state.heap(),
                statement
        );
    }

    @Override
    public String toString() {
        return "fork(" + statement + ")";
    }
}