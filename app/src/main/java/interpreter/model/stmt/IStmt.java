package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;

import java.util.Optional;

public interface IStmt {
    Optional<PrgState> execute(PrgState state) throws MyException;
    //before: 'execute' returned received state (return state)
    //now: a stmt can create a new thread => fork
    //all stmt (except ForkStmt) : return Optional.empty()
    //                             modify received state, don't create a thread
    //ForkStmt: return a PrgState

    //in all stmt: return type = Optional
    //Optional : result can be missing
}
