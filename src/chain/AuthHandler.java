package chain;

public class AuthHandler extends Handler {
    @Override
    public void handle(String request) {
        if (request.contains("auth")) {
            System.out.println("Авторизация пройдена");
        } else if (next != null) {
            next.handle(request);
        }
    }
}
