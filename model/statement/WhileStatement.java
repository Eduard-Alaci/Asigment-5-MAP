package model.statement;

import model.expression.Expression;
import model.state.ProgramState;
import model.value.BooleanValue;
import model.value.Value;
import exceptions.StatementExecutionException;

public class WhileStatement implements Statement {
    private final Expression expression;
    private final Statement statement;

    public WhileStatement(Expression expression, Statement statement) {
        this.expression = expression;
        this.statement = statement;
    }

    @Override
    public ProgramState execute(ProgramState state) {
        Value val = expression.evaluate(state.symbolTable(), state.heap());
        if (!(val instanceof BooleanValue boolVal)) {
            throw new StatementExecutionException("Condition is not boolean");
        }

        if (boolVal.value()) {

            state.executionStack().push(this);

            state.executionStack().push(statement);
        }
        return state;
    }

    @Override
    public String toString() {
        return "while(" + expression + ") " + statement;
    }
}