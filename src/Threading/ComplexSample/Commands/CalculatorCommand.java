package Threading.ComplexSample.Commands;

import Threading.ComplexSample.ProgramExecuter;
import Threading.ComplexSample.StorageService;

import java.util.concurrent.Callable;

public class CalculatorCommand<T extends Number> extends CommandBase
{
    private final CalculatorOperation op;
    private final String firstOperandAddress;
    private final String secondOperandAddress;
    private final T firstOperandConstValue;
    private final T secondOperandConstValue;
    public CalculatorCommand(String firstOperandAddress, CalculatorOperation op, String secondOperandAddress){
        this.op = op;
        this.firstOperandAddress = firstOperandAddress;
        this.secondOperandAddress = secondOperandAddress;
        this.firstOperandConstValue = null;
        this.secondOperandConstValue = null;
    }
    public CalculatorCommand(T firstOperandConstValue, CalculatorOperation op, T secondOperandConstValue){
        this.op = op;
        this.firstOperandConstValue = firstOperandConstValue;
        this.secondOperandConstValue = secondOperandConstValue;
        this.firstOperandAddress = "";
        this.secondOperandAddress = "";
    }
    public CalculatorCommand(String firstOperandAddress, CalculatorOperation op, T secondOperandConstValue){
        this.op = op;
        this.firstOperandAddress = firstOperandAddress;
        this.secondOperandConstValue = secondOperandConstValue;
        this.firstOperandConstValue = null;
        this.secondOperandAddress = "";
    }
    @Override
    public void run() {
        T firstOperandValue = fetchFirstOperandValue();
        T secondOperandValue = fetchSecondOperandValue();
        double result = calculate(firstOperandValue, secondOperandValue);
        try {
            StorageService.getInstance().store("CALC_RESULT", result);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    private double calculate(T firstOperandValue,  T secondOperandValue){
        return switch (op){
            case ADD -> Double.valueOf(firstOperandValue.doubleValue() + secondOperandValue.doubleValue());
            case SUB -> Double.valueOf(firstOperandValue.doubleValue() - secondOperandValue.doubleValue());
            case DIV -> Double.valueOf(firstOperandValue.doubleValue() / secondOperandValue.doubleValue());
            case MUL -> Double.valueOf(firstOperandValue.doubleValue() * secondOperandValue.doubleValue());
        };
    }
    private T fetchFirstOperandValue(){
        if(firstOperandConstValue == null){
            return StorageService.getInstance().get(firstOperandAddress);
        }else{
            return firstOperandConstValue;
        }
    }
    private T fetchSecondOperandValue(){
        if(secondOperandConstValue == null){
            return StorageService.getInstance().get(secondOperandAddress);
        }else{
            return secondOperandConstValue;
        }
    }
}
