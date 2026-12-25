import java.util.*;
import java.util.concurrent.locks.*;

public class S1_CloudPrintSpooler {
    static class PrintJob {
        final int threadId, pages;
        PrintJob(int threadId, int pages) { this.threadId = threadId; this.pages = pages; }
    }

    static class Spooler {
        private final Queue<PrintJob> queue = new ArrayDeque<>();
        private final int capacity = 8;
        private final ReentrantLock lock = new ReentrantLock();
        private final Condition notFull = lock.newCondition();
        private final Condition notEmpty = lock.newCondition();
        private final Condition quotaAvailable = lock.newCondition();
        private final Map<Integer, Integer> quota = new HashMap<>();
        private boolean accepting = true;

        Spooler() {
            for (int i = 1; i <= 20; i++) quota.put(i, 20);
        }

        void submit(PrintJob job) throws InterruptedException {
            lock.lock();
            try {
                while (quota.get(job.threadId) < job.pages && accepting)
                    quotaAvailable.await();
                if (!accepting) return;

                quota.put(job.threadId, quota.get(job.threadId) - job.pages);
                while (queue.size() == capacity) notFull.await();
                queue.add(job);
                System.out.printf("Thread-%02d submitted %d pages. Remaining quota=%d%n",
                        job.threadId, job.pages, quota.get(job.threadId));
                notEmpty.signal();
            } finally { lock.unlock(); }
        }

        PrintJob take() throws InterruptedException {
            lock.lock();
            try {
                while (queue.isEmpty() && accepting) notEmpty.await();
                if (queue.isEmpty()) return null;
                PrintJob job = queue.remove();
                notFull.signal();
                return job;
            } finally { lock.unlock(); }
        }

        void addQuota() throws InterruptedException {
            while (true) {
                Thread.sleep(700);
                lock.lock();
                try {
                    if (!accepting) return;
                    for (int id = 1; id <= 20; id++)
                        quota.put(id, quota.get(id) + 10);
                    System.out.println("Manager: added 10 pages to every thread's quota.");
                    quotaAvailable.signalAll();
                } finally { lock.unlock(); }
            }
        }

        void stop() {
            lock.lock();
            try {
                accepting = false;
                notEmpty.signalAll();
                notFull.signalAll();
                quotaAvailable.signalAll();
            } finally { lock.unlock(); }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Spooler spooler = new Spooler();

        Thread manager = new Thread(() -> {
            try { spooler.addQuota(); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }, "Quota-Manager");
        manager.setDaemon(true);
        manager.start();

        Thread[] workers = new Thread[2];
        for (int i = 0; i < workers.length; i++) {
            final int workerId = i + 1;
            workers[i] = new Thread(() -> {
                try {
                    PrintJob job;
                    while ((job = spooler.take()) != null) {
                        System.out.printf("Printer-%d rendering job from Thread-%02d (%d pages)%n",
                                workerId, job.threadId, job.pages);
                        Thread.sleep(job.pages * 40L);
                        System.out.printf("Printer-%d completed Thread-%02d's job.%n",
                                workerId, job.threadId);
                    }
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }, "Printer-" + (i + 1));
            workers[i].start();
        }

        Thread[] submitters = new Thread[20];
        for (int i = 0; i < submitters.length; i++) {
            final int id = i + 1;
            submitters[i] = new Thread(() -> {
                Random random = new Random();
                try {
                    for (int j = 0; j < 3; j++) {
                        spooler.submit(new PrintJob(id, random.nextInt(8) + 1));
                        Thread.sleep(random.nextInt(150) + 50);
                    }
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }, "Submitter-" + id);
            submitters[i].start();
        }

        for (Thread t : submitters) t.join();
        while (true) {
            boolean alive = false;
            for (Thread t : workers) if (t.isAlive()) alive = true;
            if (!alive) break;
            Thread.sleep(100);
            break;
        }
        Thread.sleep(2500);
        spooler.stop();
        for (Thread t : workers) t.join();
        System.out.println("Cloud print simulation finished.");
    }
}
