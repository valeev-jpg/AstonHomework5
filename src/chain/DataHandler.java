package chain;

public class DataHandler extends Handler {
    @Override
    public void handle(String request) {
        if (request.contains("data")) {
            System.out.println("Данные обработаны");
        } else if (next != null) {
            next.handle(request);
        }
    }
}
