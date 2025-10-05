class SharedPrinter {
    private boolean isOdd = true;
    synchronized void printEven(int number) {
        while (isOdd) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Even: " + number);
        isOdd = true;
        notify();
    }
    synchronized void printOdd(int number) {
        while (!isOdd) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Odd:  " + number);
        isOdd = false;
        notify();
    }
}
class EvenThread extends Thread {
    private final SharedPrinter printer;
    private final int max;
    EvenThread(SharedPrinter printer, int max) {
        this.printer = printer;
        this.max = max;
    }
    @Override
    public void run() {
        for (int i = 2; i <= max; i += 2) {
            printer.printEven(i);
        }
    }
}
class OddThread extends Thread {
    private final SharedPrinter printer;
    private final int max;
    OddThread(SharedPrinter printer, int max) {
        this.printer = printer;
        this.max = max;
    }
    @Override
    public void run() {
        for (int i = 1; i <= max; i += 2) {
            printer.printOdd(i);
        }
    }
}
public class OddEvenlock {
    public static void main(String[] args) {
        SharedPrinter printer = new SharedPrinter();
        int max = 20;
        Thread evenThread = new EvenThread(printer, max);
        Thread oddThread = new OddThread(printer, max);
        oddThread.start();
        evenThread.start();
    }
}