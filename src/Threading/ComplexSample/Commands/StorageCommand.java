package Threading.ComplexSample.Commands;

import Threading.ComplexSample.ProgramExecuter;
import Threading.ComplexSample.StorageService;

import java.util.concurrent.Callable;

public class StorageCommand<T extends Comparable<T>> extends CommandBase
{
    private final String storageCellNameTo;
    private final String storageCellNameFrom;
    private final T value;

    public static <T extends Comparable<T>> StorageCommand createStoreValueTask(String storageCellName, T value){
        return new StorageCommand<>(storageCellName, "", value);
    }
    public static <T extends Comparable<T>> StorageCommand createMoveTask(String storageCellNameFrom, String storageCellNameTo){
        return new StorageCommand<>(storageCellNameTo, storageCellNameFrom, null);
    }

    private StorageCommand(String storageCellNameTo, String storageCellNameFrom, T value){
        this.storageCellNameTo = storageCellNameTo;
        this.storageCellNameFrom = storageCellNameFrom;
        this.value = value;
    }
    @Override
    public void run() {
        if(storageCellNameFrom.equals("")) {
            StorageService.getInstance().store(storageCellNameTo, value);
        }else{
            StorageService.getInstance().move(storageCellNameTo, storageCellNameFrom);
        }
    }
}
