package Threading.ComplexSample;

import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class StorageService
{
    private static final Lock lock = new ReentrantLock();
    private Map<String, Comparable<?>> storage;
    private StorageService()
    {
        storage = new Hashtable<>();
    }
    private static StorageService instance = null;
    public static StorageService  getInstance()
    {
        lock.lock();
        if (instance == null) {
            IO.print("Initializing StorageService...");
            instance = new StorageService();
            IO.println("ok");
        }
        lock.unlock();
        return instance;
    }
    public <T extends Comparable<T>> void store(String storageCell, T value){
        storage.put(storageCell, value);
    }
    public <T extends Comparable<T>> T get(String storageCell){
        try {
            return (T) storage.get(storageCell);
        }catch (ClassCastException e){
            return null;
        }
    }

    public void move(String storageCellNameTo, String storageCellNameFrom)
    {
        storage.put(storageCellNameTo, storage.get(storageCellNameFrom));
    }
}
