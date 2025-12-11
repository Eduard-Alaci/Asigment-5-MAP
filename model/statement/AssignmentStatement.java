package model.statement;

import model.expression.Expression;
import model.state.ProgramState;
import model.value.Value;
import exceptions.StatementExecutionException;

public record AssignmentStatement(Expression expression, String variableName) implements Statement {
    @Override
    public ProgramState execute(ProgramState state) {
        var sym = state.symbolTable();
        if (!sym.isDefined(variableName)) {
            throw new StatementExecutionException("Var undefined");
        }
        Value val = expression.evaluate(sym, state.heap());
        if (!val.getType().equals(sym.getType(variableName))) {
            throw new StatementExecutionException("Type mismatch");
        }
        sym.update(variableName, val);
        return null;
    }

    @Override
    public String toString() {
        return variableName + " = " + expression;
    }
}