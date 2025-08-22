package decorator;

public class DecoratorMain {
    public static void main(String[] args) {
        Notifier notifier = new SMSDecorator(new BaseNotifier());
        notifier.send("Привет!");
    }
}
