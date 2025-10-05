import java.util.Scanner;
interface Notification {
    void notifyUser();
}
class EmailNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an Email Notification...");
    }
}
class SMSNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an SMS Notification...");
    }
}
class PushNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending a Push Notification...");
    }
}
class NotificationFactory {
    public Notification createNotification(String type) {
        if (type == null || type.isEmpty())
            return null;
        switch (type.toLowerCase()) {
            case "email":
                return new EmailNotification();
            case "sms":
                return new SMSNotification();
            case "push":
                return new PushNotification();
            default:
                System.out.println("Invalid choice! Please select Email, SMS, or Push.");
                return null;
        }
    }
}
public class FactoryMenuDrivenProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NotificationFactory factory = new NotificationFactory();
        System.out.println("=== Notification Factory ===");
        System.out.println("Enter type of notification (email / sms / push): ");
        String choice = sc.nextLine();
        Notification notification = factory.createNotification(choice);
        if (notification != null) {
            notification.notifyUser();
        }
        sc.close();
    }
}
