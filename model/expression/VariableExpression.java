package model.expression;

import model.state.SymbolTable;
import model.state.Heap;
import model.value.Value;
import exceptions.ExpressionEvaluationException;

public record VariableExpression(String variableName) implements Expression {
    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) {
        if(!symTable.isDefined(variableName)){
            throw new ExpressionEvaluationException("Variable '" + variableName + "' not defined");
        }
        return symTable.getValue(variableName);
    }
    @Override
    public String toString() { return variableName; }
}