package Threading.ComplexSample.Commands;

import Threading.ComplexSample.ProgramExecuter;
import Threading.ComplexSample.StorageService;

public class PrintCommand extends CommandBase
{
    private String textToPrint;
    private String storageCellToPrint;
    private PrintCommand(String textToPrint, String storageCellToPrint)
    {
        this.textToPrint = textToPrint;
        this.storageCellToPrint = storageCellToPrint;
    }
    public static PrintCommand createPrint(String textToPrint){
        return new PrintCommand(textToPrint,"");
    }
    public static PrintCommand createStorageCellPrint(String storageCellToPrint){
        return new PrintCommand("", storageCellToPrint);
    }

    @Override
    public void run(){
        if(storageCellToPrint.equals(""))
            IO.println(this.textToPrint);
        else
            IO.println(StorageService.getInstance().get(storageCellToPrint));
    }
}
