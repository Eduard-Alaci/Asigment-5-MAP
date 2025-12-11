package model.statement;

import model.expression.Expression;
import model.state.ProgramState;
import model.type.RefType;
import model.value.RefValue;
import model.value.Value;
import exceptions.StatementExecutionException;

public record WriteHeapStatement(String varName, Expression expression) implements Statement {
    @Override
    public ProgramState execute(ProgramState state) {
        var symTable = state.symbolTable();
        var heap = state.heap();

        if (!symTable.isDefined(varName))
            throw new StatementExecutionException("Variable " + varName + " not defined");

        Value varVal = symTable.getValue(varName);
        if (!(varVal instanceof RefValue refVal))
            throw new StatementExecutionException("Variable " + varName + " not RefValue");

        if (!heap.contains(refVal.getAddr()))
            throw new StatementExecutionException("Address " + refVal.getAddr() + " not in heap");

        Value evalVal = expression.evaluate(symTable, heap);
        if (!evalVal.getType().equals(((RefType) refVal.getType()).getInner()))
            throw new StatementExecutionException("Type mismatch for Heap Write");

        heap.put(refVal.getAddr(), evalVal);
        return state;
    }
    @Override
    public String toString() { return "wH(" + varName + ", " + expression + ")"; }
}