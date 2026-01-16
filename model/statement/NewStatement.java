package model.statement;

import model.expression.Expression;
import model.state.ProgramState;
import model.type.RefType;
import model.value.RefValue;
import model.value.Value;
import exceptions.StatementExecutionException;

public record NewStatement(String varName, Expression expression) implements Statement {
    @Override
    public ProgramState execute(ProgramState state) {
        var symTable = state.symbolTable();
        var heap = state.heap();

        if (!symTable.isDefined(varName)) {
            throw new StatementExecutionException("Variable " + varName + " not defined");
        }
        if (!(symTable.getType(varName) instanceof RefType refType)) {
            throw new StatementExecutionException("Variable " + varName + " not RefType");
        }

        Value val = expression.evaluate(symTable, heap);
        if (!val.getType().equals(refType.getInner())) {
            throw new StatementExecutionException("Type mismatch: " + refType.getInner() + " vs " + val.getType());
        }

        int addr = heap.allocate(val);
        symTable.update(varName, new RefValue(addr, refType.getInner()));

        return null;
    }

    @Override
    public String toString() { return "new(" + varName + ", " + expression + ")"; }
}