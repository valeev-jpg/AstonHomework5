package proxy;

public class RealService implements Service {
    @Override
    public void request() {
        System.out.println("Выполняется запрос к реальному сервису");
    }
}
