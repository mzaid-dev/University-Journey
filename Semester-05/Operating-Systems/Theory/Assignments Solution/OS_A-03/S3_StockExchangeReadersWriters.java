import java.util.*;
import java.util.concurrent.Semaphore;

public class S3_StockExchangeReadersWriters {
    static class Stock {
        final String symbol, company;
        double price;
        Stock(String symbol, String company, double price) {
            this.symbol = symbol; this.company = company; this.price = price;
        }
    }

    static final List<Stock> stocks = new ArrayList<>();
    static final Semaphore mutex = new Semaphore(1);
    static final Semaphore wrt = new Semaphore(1);
    static final Semaphore portalSlots = new Semaphore(8);
    static int readCount = 0;

    static Stock randomStock() {
        return stocks.get(new Random().nextInt(stocks.size()));
    }

    static void seller(int id) throws InterruptedException {
        if (!portalSlots.tryAcquire()) {
            System.out.printf("Seller-%02d rejected: portal already has 8 users.%n", id);
            return;
        }
        try {
            mutex.acquire();
            readCount++;
            if (readCount == 1) wrt.acquire();
            mutex.release();

            Stock s = randomStock();
            System.out.printf("Seller-%02d reading %s price Rs. %.2f (readers=%d)%n",
                    id, s.symbol, s.price, readCount);
            Thread.sleep(80);

            mutex.acquire();
            readCount--;
            if (readCount == 0) wrt.release();
            mutex.release();
        } finally { portalSlots.release(); }
    }

    static void buyer(int id) throws InterruptedException {
        if (!portalSlots.tryAcquire()) {
            System.out.printf("Buyer-%02d rejected: portal already has 8 users.%n", id);
            return;
        }
        try {
            System.out.printf("Buyer-%02d waiting for exclusive access.%n", id);
            wrt.acquire();
            Stock s = randomStock();
            double oldPrice = s.price;
            s.price = Math.max(0.01, s.price + (new Random().nextBoolean() ? 0.05 : -0.05));
            System.out.printf("Buyer-%02d completed transaction on %s: Rs. %.2f -> Rs. %.2f%n",
                    id, s.symbol, oldPrice, s.price);
            Thread.sleep(100);
            wrt.release();
        } finally { portalSlots.release(); }
    }

    public static void main(String[] args) throws InterruptedException {
        stocks.add(new Stock("UNITY", "Unity Foods", 8.63));
        stocks.add(new Stock("WTL", "WorldCall Telecom", 1.15));
        stocks.add(new Stock("SSGC", "Sui Southern Gas", 22.87));
        stocks.add(new Stock("CNERGY", "Cnergyico PK", 10.33));
        stocks.add(new Stock("BOP", "Bank of Punjab", 27.53));
        stocks.add(new Stock("LSECL", "LSE Capital", 1.06));
        stocks.add(new Stock("FNEL", "First National Equities", 1.04));
        stocks.add(new Stock("SELECT", "Select Technologies", 23.96));
        stocks.add(new Stock("TOMCL", "The Organic Meat Company", 27.47));
        stocks.add(new Stock("TPLP", "TPL Properties", 10.25));

        Thread[] transactions = new Thread[100];
        Random random = new Random();
        for (int i = 0; i < transactions.length; i++) {
            final int id = i + 1;
            final boolean isBuyer = random.nextBoolean();
            transactions[i] = new Thread(() -> {
                try {
                    if (isBuyer) buyer(id); else seller(id);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, (isBuyer ? "Buyer-" : "Seller-") + id);
            transactions[i].start();
            Thread.sleep(10);
        }
        for (Thread t : transactions) t.join();
        System.out.println("Stock exchange simulation finished.");
    }
}
