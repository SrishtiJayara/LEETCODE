import java.util.concurrent.Semaphore;

class Foo {
    private final Semaphore secondReady = new Semaphore(0);
    private final Semaphore thirdReady = new Semaphore(0);

    public Foo() {
        
    }

    public void first(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        secondReady.release();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        secondReady.acquire();
        printSecond.run();
        thirdReady.release();
    }

    public void third(Runnable printThird) throws InterruptedException {
        thirdReady.acquire();
        printThird.run();
    }
}