Problem Statement 9:

9. Share market/ Stock Application or Movie ticket booking Application: Develop a multithreaded application to purchase shares of a company for the multiple buyers. (Use concept of multithreading and synchronization).

Code:
class Company {
    private int availableShares;

    public Company(int availableShares) {
        this.availableShares = availableShares;
    }

    public synchronized void buyShares(String buyerName, int sharesToBuy) {
        System.out.println(buyerName + " is trying to buy " + sharesToBuy + " shares.");
        
        if (availableShares >= sharesToBuy) {
            System.out.println(buyerName + " successfully purchased " + sharesToBuy + " shares.");
            availableShares -= sharesToBuy;
            System.out.println("Shares remaining: " + availableShares);
        } else {
            System.out.println(buyerName + " failed to purchase. Only " + availableShares + " shares available.");
        }
        System.out.println("--------------------------------------");
    }
}

class Buyer extends Thread {
    private Company company;
    private int sharesToBuy;

    public Buyer(Company company, String name, int sharesToBuy) {
        super(name);
        this.company = company;
        this.sharesToBuy = sharesToBuy;
    }

    @Override
    public void run() {
        company.buyShares(Thread.currentThread().getName(), sharesToBuy);
    }
}

public class ShareMarketApp {
    public static void main(String[] args) {
        Company techCorp = new Company(100);

        Buyer buyer1 = new Buyer(techCorp, "Alice", 40);
        Buyer buyer2 = new Buyer(techCorp, "Bob", 70);
        Buyer buyer3 = new Buyer(techCorp, "Charlie", 50);

        buyer1.start();
        buyer2.start();
        buyer3.start();
    }
}



