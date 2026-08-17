package Threading.Simple;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main
{
    public static void main(String[] args){
        new Main().Test();
    }
    public void Test(){
        ExecutorService executorService = Executors.newFixedThreadPool(5);

        // Ohne rückgabe

        executorService.execute(new PrinterService("Task1_withExecute" ,10));
        Future<?> task1Future = executorService.submit(new PrinterService("Task1_withFuture" ,10));

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        try {
            task1Future.get();
        }catch (ExecutionException e) {
            IO.println(e.getMessage());
        }catch (InterruptedException e){
            IO.println(e.getMessage());
        }

        // Mit rückgabe

        Future<Double> addResult = executorService.submit(new CalculatorService(Operation.ADD, 10, 30.5));
        try {
            IO.println(addResult.get());
        }catch (ExecutionException e) {
            IO.println(e.getMessage());
        }catch (InterruptedException e){
            IO.println(e.getMessage());
        }

        // Berechnet alle Werte in Threads

        List<CalculatorService> calcs = new ArrayList<>();
        calcs.add(new CalculatorService(Operation.SUB, 10, 30.5));
        calcs.add(new CalculatorService(Operation.DIV, 10, 30.5));
        calcs.add(new CalculatorService(Operation.MUL, 10, 30.5));
        try {
            List<Future<Double>> resultOfAllCalcs = executorService.invokeAll(calcs);
            for (Future<Double> resultOfAllCalc : resultOfAllCalcs) {
                IO.println(resultOfAllCalc.get());
            }
        }catch (Exception e){
            IO.println(e.getMessage());
        }

        executorService.close();
    }
    private class PrinterService implements Runnable{
        private final String text;
        private final int countOfLines;
        public PrinterService(String text, int countOfLines){
            this.text = text;
            this.countOfLines = countOfLines;
        }
        @Override
        public void run() {
            for(int i = 0; i < countOfLines; i++){
                System.out.println(text);
            }
        }
    }
    private class CalculatorService implements Callable<Double>
    {
        private final Operation op;
        private final double firstOperand;
        private final double secondOperand;
        public CalculatorService(Operation op, double firstOperand, double secondOperand){
            this.op = op;
            this.firstOperand = firstOperand;
            this.secondOperand = secondOperand;
        }
        @Override
        public Double call() throws Exception {
            return switch (op){
                case ADD -> firstOperand + secondOperand;
                case SUB -> firstOperand - secondOperand;
                case DIV -> firstOperand / secondOperand;
                case MUL -> firstOperand * secondOperand;
            };
        }
    }
    private enum Operation{
        ADD,
        SUB,
        MUL,
        DIV,
    }
}
