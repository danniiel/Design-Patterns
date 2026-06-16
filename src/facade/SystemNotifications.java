package facade;

public class SystemNotifications {
    public void sendConfirmation(String email, String trackingId) {
        System.out.println("📧 [Email] Confirmación enviada a " + email +
                                   " | Tracking: " + trackingId);
    }
}
