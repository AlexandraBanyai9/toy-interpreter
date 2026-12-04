package interpreter.model;

import interpreter.exceptions.ADTException;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.stmt.IStmt;
import interpreter.model.stmt.NopStmt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrgStateTest {
    @Test
    void constructorPushesProgramOnStack() throws ADTException {
        IStmt prg = new NopStmt();
        PrgState state = PrgState.of(prg);
        assertSame(prg, state.getExeStack().pop());
    }


    //A5

    @Test
    void idsAreDistinct() {
        PrgState a = PrgState.of(new NopStmt());
        PrgState b = PrgState.of(new NopStmt());

        assertNotEquals(a.getId(), b.getId());
    }

    @Test
    void isNotCompletedUntilTheStackIsEmpty() throws MyException {
        PrgState state = PrgState.of(new NopStmt());
        assertTrue(state.isNotCompleted());

        state.oneStep(); // pops and executes nop

        assertFalse(state.isNotCompleted());
    }

    @Test
    void oneStepOnAnEmptyStackThrows() throws MyException {
        PrgState state = PrgState.of(new NopStmt());
        state.oneStep(); // the stack is now empty

        assertThrows(StatementException.class, state::oneStep);
    }

}