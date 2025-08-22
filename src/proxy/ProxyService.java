package proxy;

public class ProxyService implements Service {
    private RealService realService;

    @Override
    public void request() {
        if (realService == null) {
            realService = new RealService();
        }
        System.out.println("Проверка доступа...");
        realService.request();
    }
}
