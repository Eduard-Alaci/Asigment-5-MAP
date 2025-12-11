package model.expression;

import model.state.SymbolTable;
import model.state.Heap;
import model.value.Value;

public interface Expression {
    Value evaluate(SymbolTable symTable, Heap heap);
}