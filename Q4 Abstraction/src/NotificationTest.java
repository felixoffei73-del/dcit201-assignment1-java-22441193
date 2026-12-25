//StudentName: FELIX OFFEI
//Student ID: 22441193
//Question 4: Abstraction


public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your lecture has been moved to a new classroom."
        ));

        service.add(new EmailNotification(
                "felix@example.com",
                "Please check your course registration details."
        ));

        service.add(new PushNotification(
                "tok_123456789",
                "A new notice has been posted on the student portal."
        ));

        service.add(new SmsNotification(
                "12345",
                "This SMS has an invalid recipient."
        ));

        String longMessage = "This is a long SMS message sent to students. "
                + "It contains more than one hundred and sixty characters "
                + "so that the system can calculate the correct SMS cost. "
                + "Thank you.";
        service.add(new SmsNotification(
                "0201234567",
                longMessage
        ));

        System.out.println("NOTIFICATION RESULTS");
        System.out.println("--------------------");

        double totalCost = service.sendAll();

        System.out.println();
        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        System.out.println();
        System.out.println("SCHEDULED NOTIFICATIONS");
        System.out.println("-----------------------");

        service.scheduleAll("2026-12-20 10:00");
    }
}
