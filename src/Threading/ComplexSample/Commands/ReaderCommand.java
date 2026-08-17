package Threading.ComplexSample.Commands;

import Threading.ComplexSample.ProgramExecuter;
import Threading.ComplexSample.StorageService;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public class ReaderCommand extends CommandBase
{
    private String storageCellToStoreIn;
    public ReaderCommand(String storageCellToStoreIn){
        this.storageCellToStoreIn = storageCellToStoreIn;
    }
    @Override
    public void run() {
        StorageService.getInstance().store(storageCellToStoreIn, IO.readln());
    }
}
