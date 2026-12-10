Problem Statement 8:
8. Write a program to create threads using Runnable interface and Thread class. Demonstrate the use of various methods of the Thread class (Methods for Thread priorities , join etc).

Code:
class ThreadByClass extends Thread {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " (Priority: " + Thread.currentThread().getPriority() + ") is running.");
        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }
        System.out.println(Thread.currentThread().getName() + " has finished execution.");
    }
}

class ThreadByInterface implements Runnable {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " (Priority: " + Thread.currentThread().getPriority() + ") is running.");
        try {
            Thread.sleep(1500); 
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }
        System.out.println(Thread.currentThread().getName() + " has finished execution.");
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        System.out.println("Main thread started: " + Thread.currentThread().getName());

        ThreadByClass t1 = new ThreadByClass();
        t1.setName("Thread-Class");
        t1.setPriority(Thread.MAX_PRIORITY); 

        ThreadByInterface runnableObj = new ThreadByInterface();
        Thread t2 = new Thread(runnableObj);
        t2.setName("Thread-Interface");
        t2.setPriority(Thread.MIN_PRIORITY); 

        System.out.println("Is " + t1.getName() + " alive before start? " + t1.isAlive());

        t1.start();
        t2.start();

        System.out.println("Is " + t1.getName() + " alive after start? " + t1.isAlive());

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted: " + e.getMessage());
        }

        System.out.println("Main thread finished execution. Both child threads have joined.");
    }
}

