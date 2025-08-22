package decorator;

public class SMSDecorator implements Notifier {
    private Notifier notifier;

    public SMSDecorator(Notifier notifier) {
        this.notifier = notifier;
    }

    @Override
    public void send(String message) {
        notifier.send(message);
        System.out.println("Дополнительно отправлено SMS: " + message);
    }
}
