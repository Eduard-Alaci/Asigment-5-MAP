package model.state;

import model.value.Value;
import java.util.HashMap;
import java.util.Map;

public class MapHeap implements Heap {
    private Map<Integer, Value> map;
    private int freeLocation;

    public MapHeap() {
        this.map = new HashMap<>();
        this.freeLocation = 1;
    }

    @Override
    public int allocate(Value value) {
        this.map.put(freeLocation, value);
        return freeLocation++;
    }

    @Override
    public Value get(int address) { return map.get(address); }

    @Override
    public void put(int address, Value value) { map.put(address, value); }

    @Override
    public boolean contains(int address) { return map.containsKey(address); }

    @Override
    public void setContent(Map<Integer, Value> content) { this.map = content; }

    @Override
    public Map<Integer, Value> getContent() { return map; }

    @Override
    public String toString() { return map.toString(); }
}