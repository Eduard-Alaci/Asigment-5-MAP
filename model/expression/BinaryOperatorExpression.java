package model.expression;

import model.state.SymbolTable;
import model.state.Heap;
import model.type.IntType;
import model.type.BoolType;
import model.value.BooleanValue;
import model.value.IntegerValue;
import model.value.Value;
import exceptions.ExpressionEvaluationException;

public record BinaryOperatorExpression(String operator, Expression left, Expression right) implements Expression {

    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) {
        var leftVal = left.evaluate(symTable, heap);
        var rightVal = right.evaluate(symTable, heap);

        switch (operator) {
            case "+", "-", "*", "/":
                if (!leftVal.getType().equals(new IntType()) || !rightVal.getType().equals(new IntType()))
                    throw new ExpressionEvaluationException("Operands must be integers");
                int n1 = ((IntegerValue)leftVal).value();
                int n2 = ((IntegerValue)rightVal).value();
                return switch (operator) {
                    case "+" -> new IntegerValue(n1 + n2);
                    case "-" -> new IntegerValue(n1 - n2);
                    case "*" -> new IntegerValue(n1 * n2);
                    case "/" -> {
                        if (n2 == 0) throw new ExpressionEvaluationException("Division by zero");
                        yield new IntegerValue(n1 / n2);
                    }
                    default -> throw new ExpressionEvaluationException("Unreachable");
                };

            case "&&", "||":
                if (!leftVal.getType().equals(new BoolType()) || !rightVal.getType().equals(new BoolType()))
                    throw new ExpressionEvaluationException("Operands must be booleans");
                boolean b1 = ((BooleanValue)leftVal).value();
                boolean b2 = ((BooleanValue)rightVal).value();
                return switch (operator) {
                    case "&&" -> new BooleanValue(b1 && b2);
                    case "||" -> new BooleanValue(b1 || b2);
                    default -> throw new ExpressionEvaluationException("Unreachable");
                };

            case "<", "<=", "==", "!=", ">", ">=":
                if (!leftVal.getType().equals(new IntType()) || !rightVal.getType().equals(new IntType()))
                    throw new ExpressionEvaluationException("Operands must be integers");
                int i1 = ((IntegerValue)leftVal).value();
                int i2 = ((IntegerValue)rightVal).value();
                return switch (operator) {
                    case "<"  -> new BooleanValue(i1 < i2);
                    case "<=" -> new BooleanValue(i1 <= i2);
                    case "==" -> new BooleanValue(i1 == i2);
                    case "!=" -> new BooleanValue(i1 != i2);
                    case ">"  -> new BooleanValue(i1 > i2);
                    case ">=" -> new BooleanValue(i1 >= i2);
                    default -> throw new ExpressionEvaluationException("Unreachable");
                };
        }
        throw new ExpressionEvaluationException("Unknown operator: " + operator);
    }

    @Override
    public String toString() { return "(" + left + " " + operator + " " + right + ")"; }
}