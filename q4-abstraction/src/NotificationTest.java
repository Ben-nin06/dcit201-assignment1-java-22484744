// Name: BENJAMIN BENNIN
// Student ID: 22484744
// Question: 4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        String longMessage = "Hello everyone, just a quick reminder that the faculty meeting will take place tomorrow. "
                + "Please try to arrive on time, and remember to bring any questions or updates you would like to discuss. "
                + "We look forward to seeing you all.";

        SmsNotification sms = new SmsNotification(
                "0595111222", longMessage);

        EmailNotification email = new EmailNotification(
                "bennin45@gmail.com",
                "Your faculty registration has been successfully received. Thank you.");

        PushNotification push = new PushNotification(
                "tok_student2026",
                "Your department has uploaded new academic announcements.");

        EmailNotification invalidEmail = new EmailNotification(
                "bennin45gmail.com",
                "Please check your email address.");

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidEmail);

        System.out.println("STUDENT NOTIFICATION SERVICE");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n",
                totalCost);

        System.out.println("\nSCHEDULING NOTIFICATIONS");

        service.scheduleAll("2026-12-23 10:30");
    }
}
