package solid.lsp.problem;

public class SMSNotification extends Notification {
    public void sendEmail(String to, String subject, String body) {
        throw new UnsupportedOperationException("SMS cannot send email");
    }
}
