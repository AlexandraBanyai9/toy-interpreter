package interpreter.repository;

import interpreter.model.PrgState;
import interpreter.model.stmt.NopStmt;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {
    @Test
    void getPrgListReturnsACopy() {
        Repository repo = new Repository(PrgState.of(new NopStmt()), "unused.txt");

        List<PrgState> list = repo.getPrgList();
        list.clear();

        assertEquals(1, repo.getPrgList().size());
    }
}