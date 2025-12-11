package model.state;

import model.value.Value;
import java.util.Map;

public interface Heap {
    int allocate(Value value);
    Value get(int address);
    void put(int address, Value value);
    boolean contains(int address);
    void setContent(Map<Integer, Value> content);
    Map<Integer, Value> getContent();
}