package Threading.ComplexSample.Commands;

import Threading.ComplexSample.ProgramExecuter;
import Threading.ComplexSample.StorageService;

import java.util.concurrent.Callable;

public class ComparatorCommand<T extends Comparable<T>> extends CommandBase
{
    private final ComparisonOperation op;
    private final String firstOperandName;
    private final String secondOperandName;
    private final int jumpIfFalseAddress;
    private final int jumpIfTrueAddress;
    public ComparatorCommand(String firstOperandName, ComparisonOperation op, String secondOperandName, int jumpIfTrueAddress, int jumpIfFalseAddress)
    {
        this.firstOperandName = firstOperandName;
        this.secondOperandName = secondOperandName;
        this.jumpIfFalseAddress = jumpIfFalseAddress;
        this.jumpIfTrueAddress = jumpIfTrueAddress;
        this.op = op;
    }
    public ComparatorCommand(String firstOperandName, ComparisonOperation op, String secondOperandName, int jumpIfTrueAddress)
    {
        this.firstOperandName = firstOperandName;
        this.secondOperandName = secondOperandName;
        this.jumpIfFalseAddress = -1;
        this.jumpIfTrueAddress = jumpIfTrueAddress;
        this.op = op;
    }
    @Override
    public void run(){
        T firstOperandValue = StorageService.getInstance().get(firstOperandName);
        T secondOperandValue = StorageService.getInstance().get(secondOperandName);
        if(compare(firstOperandValue, secondOperandValue))
        {
            executer.jumpTo(jumpIfTrueAddress);
        }
        else if(jumpIfFalseAddress > -1)
        {
            executer.jumpTo(jumpIfFalseAddress);
        }
    }
    private boolean compare(T firstOperandValue, T secondOperandValue)
    {
        return switch (op){
            case EQUALS ->  isEqual(firstOperandValue, secondOperandValue);
            case NOT_EQUALS ->  !isEqual(firstOperandValue, secondOperandValue);
            case GREATER_THAN -> greaterThan(firstOperandValue, secondOperandValue);
            case GREATER_OR_EQUALS -> isEqual(firstOperandValue, secondOperandValue) || greaterThan(firstOperandValue, secondOperandValue);
            case LESS_THAN -> lessThan(firstOperandValue, secondOperandValue);
            case LESS_OR_EQUALS -> isEqual(firstOperandValue, secondOperandValue) || lessThan(firstOperandValue, secondOperandValue);
        };
    }
    private boolean isEqual(Object firstOperand, Object secondOperand){
        return firstOperand.equals(secondOperand);
    }
    private boolean lessThan(T firstOperand, T secondOperand) {
        return firstOperand.compareTo(secondOperand) < 0;
    }
    private boolean greaterThan(T firstOperand, T secondOperand) {
        return firstOperand.compareTo(secondOperand) > 0;
    }
}
