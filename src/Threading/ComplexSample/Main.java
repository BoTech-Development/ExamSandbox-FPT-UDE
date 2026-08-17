package Threading.ComplexSample;

import Threading.ComplexSample.Commands.*;

public class Main
{
    public static void main(String[] args)
    {
        Thread p1 = new Thread(() -> {
            ProgramExecuter executer = new ProgramExecuter();
            executer.addCommand(StorageCommand.createStoreValueTask("Zahl1", 25));
            executer.addCommand(StorageCommand.createStoreValueTask("Zahl2", 13));
            executer.addCommand(new CalculatorCommand<>("Zahl1", CalculatorOperation.ADD, "Zahl2"));
            executer.addCommand(PrintCommand.createPrint("Result is:"));
            executer.addCommand(PrintCommand.createStorageCellPrint("CALC_RESULT"));
            executer.execute();
        });
        Thread p2 = new Thread(() -> {
            ProgramExecuter executer = new ProgramExecuter();
            executer.addCommand(StorageCommand.createStoreValueTask("maxLoopCount", 25.0)); // 0: int maxLoopCount = 25
            executer.addCommand(StorageCommand.createStoreValueTask("i", 0.0)); // 1: int i = 0
            executer.addCommand(PrintCommand.createStorageCellPrint("i")); // 2: IO.println(i);
            executer.addCommand(new CalculatorCommand<>("i",  CalculatorOperation.ADD, 1.0)); // 3: i++;
            executer.addCommand(StorageCommand.createMoveTask("CALC_RESULT", "i")); // 4
            executer.addCommand(new ComparatorCommand("i", ComparisonOperation.LESS_THAN, "maxLoopCount", 2,6)); // 5: if(i < maxLoopCount) then 2 else 6
            executer.addCommand(PrintCommand.createPrint("finished.")); // 6
            executer.execute();
        });
        p1.start();
        p2.start();
    }
}
