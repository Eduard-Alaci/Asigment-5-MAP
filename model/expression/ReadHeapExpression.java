package model.expression;

import model.state.Heap;
import model.state.SymbolTable;
import model.value.RefValue;
import model.value.Value;
import exceptions.ExpressionEvaluationException;

public record ReadHeapExpression(Expression expression) implements Expression {
    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) {
        Value val = expression.evaluate(symTable, heap);
        if (!(val instanceof RefValue refVal)) {
            throw new ExpressionEvaluationException("Expression not a RefValue");
        }
        int addr = refVal.getAddr();
        if (!heap.contains(addr)) {
            throw new ExpressionEvaluationException("Address " + addr + " not in heap");
        }
        return heap.get(addr);
    }

    @Override
    public String toString() { return "rH(" + expression + ")"; }
}