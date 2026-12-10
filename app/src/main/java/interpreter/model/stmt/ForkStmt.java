package interpreter.model.stmt;


import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyStack;

import java.util.Optional;

// fork(stmt) => new thread : a PrgState with his own stack, which starts from Stmt
// parent: continues with the rest of the program
// fork was removed from the stack by oneStep()
// child receives:
// - ExeStack new, with Stmt1 on it
// - SymTable - copy from parent
// - Heap, FileTable, Out - same objects (shared)
// - id new

public record ForkStmt(IStmt stmt) implements IStmt { // S14
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {
        PrgState child = new PrgState(new MyStack<>(),
                state.getSymTable().copy(),   // a copy: not shared
                state.getOut(),               // shared
                state.getFileTable(),         // shared
                state.getHeap(),              // shared
                stmt);                        // the program of the child
        return Optional.of(child);
    }
    @Override public String toString() { return "fork(" + stmt + ")"; }
}
