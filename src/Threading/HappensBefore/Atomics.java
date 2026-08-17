package Threading.HappensBefore;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public class Atomics
{
    private AtomicInteger integerValue = new AtomicInteger(0);
    private AtomicLong longValue = new AtomicLong(0);
    private AtomicBoolean boolValue = new AtomicBoolean(false);
    private AtomicReference<SomeObject> someObjectValue = new AtomicReference<>(new SomeObject());

    public void test(){
        integerValue.addAndGet(5);
    }

    public class SomeObject{

    }
}

