package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.BoolValue;

import java.util.Optional;


public record WhileStmt(IExp cond, IStmt body) implements IStmt { // S13
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {
        // TODO: evaluate cond; not a BoolValue -> StatementException
        if(!(cond.eval(state.getSymTable(), state.getHeap()) instanceof BoolValue(boolean b)))
            throw new StatementException("while: condition " + cond + " is not a boolean");

        // true: push this, then push body; false: do nothing
        if (b) {
            state.getExeStack().push(this);
            state.getExeStack().push(body);
        }
        return Optional.empty();
    }
    @Override public String toString() { return "(while (" + cond + ") " + body + ")"; }
}
