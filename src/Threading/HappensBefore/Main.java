package Threading.HappensBefore;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public class Main
{
    private AtomicBoolean ready = new AtomicBoolean(false);

    public void HappensBeforeIssue(){
        Runnable reader = () -> {
            while (!ready.get()) {
               // IO.println("waiting...");
            }
            IO.println("ready");
        };

        Runnable writer = () -> {
            for (int i = 0; i <= 1000; i++) {
                IO.println("doing something " + i);
            }
            ready.set(true);
        };
        try (ExecutorService executorService = Executors.newCachedThreadPool()) {
            executorService.execute(reader);
            executorService.execute(writer);
        }
    }

    public static void main(String[] args) {
        new Main().HappensBeforeIssue();
    }
}
