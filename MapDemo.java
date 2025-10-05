import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
public class MapDemo {
    public static void main(String[] args) throws InterruptedException {
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> concurrentMap = new ConcurrentHashMap<>();
        Runnable hashMapTask = () -> {
            for (int i = 1; i <= 1000; i++) {
                hashMap.put(i, "Value " + i);
            }
        };
        Runnable concurrentMapTask = () -> {
            for (int i = 1; i <= 1000; i++) {
                concurrentMap.put(i, "Value " + i);
            }
        };
        Thread t1 = new Thread(hashMapTask);
        Thread t2 = new Thread(hashMapTask);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("HashMap Size: " + hashMap.size());
        Thread t3 = new Thread(concurrentMapTask);
        Thread t4 = new Thread(concurrentMapTask);
        t3.start();
        t4.start();
        t3.join();
        t4.join();
        System.out.println("ConcurrentHashMap Size: " + concurrentMap.size());
    }
}
