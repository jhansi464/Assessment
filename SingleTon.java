public class SingleTon {
    private static volatile SingleTon instance;
    private SingleTon() {
        System.out.println("Singleton instance created!");
    }
    public static SingleTon getInstance() {
        if (instance == null) {
            synchronized (SingleTon.class) {
                if (instance == null) {
                    instance = new SingleTon();
                }
            }
        }
        return instance;
    }
    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }
    public static void main(String[] args) {
        Runnable task = () -> {
            SingleTon obj = SingleTon.getInstance();
            obj.showMessage();
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);
        Thread t4=new Thread(task);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
