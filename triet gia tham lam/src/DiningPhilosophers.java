import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
class Philosopher implements Runnable {
    private final int id;
    private final Lock leftFork;
    private final Lock rightFork;
    public Philosopher(int id, Lock leftFork, Lock rightFork) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
    }
    private void log(String action) throws InterruptedException {
        System.out.println("Philosopher " + id + ": " + action);
        // Simulate time passing (thinking or eating)
        Thread.sleep((long) (Math.random() * 800));
    }
    @Override
    public void run() {
        try {
            while (true) {
                log("is thinking...");
                if (id == 4) {
                    rightFork.lock();
                    log("picked up RIGHT fork");
                    leftFork.lock();
                    log("picked up LEFT fork -> START EATING");
                } else {
                    leftFork.lock();
                    log("picked up LEFT fork");
                    rightFork.lock();
                    log("picked up RIGHT fork -> START EATING");
                }
                try {
                    log("is eating deliciously...");
                } finally {
                    // Always unlock in a finally block to ensure forks are released
                    leftFork.unlock();
                    rightFork.unlock();
                    log("put down both forks and is resting.");
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Philosopher " + id + " was interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}
public class DiningPhilosophers {
    public static void main(String[] args) {
        final int NUM_PHILOSOPHERS = 5;
        Lock[] forks = new ReentrantLock[NUM_PHILOSOPHERS];
        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            forks[i] = new ReentrantLock();
        }
        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            Lock leftFork = forks[i];
            Lock rightFork = forks[(i + 1) % NUM_PHILOSOPHERS];
            Thread t = new Thread(new Philosopher(i, leftFork, rightFork));
            t.start();
        }
        System.out.println("Simulation started with " + NUM_PHILOSOPHERS + " philosophers.");
    }
}