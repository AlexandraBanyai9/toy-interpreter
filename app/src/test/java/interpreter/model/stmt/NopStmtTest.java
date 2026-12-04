package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class NopStmtTest {
    @Test
    void leavesStateUnchanged() throws MyException {
        PrgState state = PrgState.of(new NopStmt());
        state.getSymTable().put("a", new IntValue(1));

        Optional<PrgState> result = new NopStmt().execute(state);

        assertTrue(result.isEmpty());
        assertEquals(new IntValue(1), state.getSymTable().lookup("a"));
        assertEquals(0, state.getOut().size());
    }
}