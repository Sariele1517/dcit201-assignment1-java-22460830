// Name: Sarah Donkoh | Student ID: 22460830 | Question: Q4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Dear student, please note that all DCIT 201 lab sessions and code walkthroughs "
                + "will be held on campus after the break. Ensure your GitHub repositories and Sakai uploads "
                + "are submitted before the deadline.";

        service.add(new SmsNotification("0241112233", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Lab schedule update for DCIT 201."));
        service.add(new PushNotification("tok_device_98765", "New announcement posted."));
        service.add(new SmsNotification("12345", "Invalid number test"));

        double total = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", total);
        service.scheduleAll("2026-12-28 09:00");
    }
}
