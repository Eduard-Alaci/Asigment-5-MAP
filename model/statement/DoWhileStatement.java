package model.statement;

import model.expression.Expression;
import model.state.ProgramState;

public class DoWhileStatement implements Statement {
    private final Statement statement;
    private final Expression expression;

    public DoWhileStatement(Statement statement, Expression expression) {
        this.statement = statement;
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) {

        state.executionStack().push(new WhileStatement(expression, statement));

        state.executionStack().push(statement);

        return state;
    }

    @Override
    public String toString() {
        return "do {" + statement + "} while (" + expression + ")";
    }
}