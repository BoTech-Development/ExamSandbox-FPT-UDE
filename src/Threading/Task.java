package Threading;

import java.util.concurrent.Callable;

public class Task<T extends Object> implements Callable<T>{
    private final Callable<T> callable;
    public Task(Callable<T> callable)
    {
        this.callable = callable;
    }
    @Override
    public T call() throws Exception {
        return callable.call();
    }
    public static Task simpleTaskFactory(){
        return new Task<>(() -> "Bello");
    }

    public static void main(String[] args) throws Exception {
        Task<String> task = simpleTaskFactory();
        IO.println(task.call());
    }
}
