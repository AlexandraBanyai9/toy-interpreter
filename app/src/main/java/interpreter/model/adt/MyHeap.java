package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import interpreter.model.value.IValue;

import java.util.HashMap;
import java.util.Map;

// all threads: same Heap, FileTable, Out
//for every thread: ExeStack, SymTable
// without synchronised: two threads could receive same address from MyHeap.allocate,
// MyList.add can loose a value, HashMap can be corrupted

public class MyHeap implements IHeap {
    private Map<Integer, IValue> heap = new HashMap<>();
    private int nextFree = 1;                         // address 0 means null

    @Override
    public synchronized int allocate(IValue value) { // one thread at a time
        int address = nextFree++;
        heap.put(address, value);
        return address;
    }
    @Override
    public synchronized void setContent(Map<Integer, IValue> content) {
        heap = new HashMap<>(content);
    }

    @Override
    public synchronized boolean isDefined(int address){
        return heap.containsKey(address);
    }

    @Override
    public synchronized IValue get(int address) throws ADTException{
        if(!isDefined(address))
            throw new ADTException("address " + address + " is not in the heap");
        return heap.get(address);
    }

    @Override
    public synchronized void update(int address, IValue value) throws ADTException{
        if(!isDefined(address))
            throw new ADTException("address " + address + " is not in the heap");
        heap.put(address, value);
    }

    @Override
    public synchronized Map<Integer, IValue> getContent(){
        return Map.copyOf(heap);
    }

    @Override
    public synchronized String toString(){
        return heap.toString();
    }
}