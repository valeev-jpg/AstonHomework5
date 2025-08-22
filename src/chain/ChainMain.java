package chain;

public class ChainMain {
    public static void main(String[] args) {
        Handler auth = new AuthHandler();
        Handler data = new DataHandler();

        auth.setNext(data);

        auth.handle("auth");
        auth.handle("data");
    }
}
