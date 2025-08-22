import strategy.StrategyMain;
import chain.ChainMain;
import builder.BuilderMain;
import proxy.ProxyMain;
import decorator.DecoratorMain;
import adapter.AdapterMain;

public class Main {
    public static void main(String[] args) {
        System.out.println("Паттерн: strategy");
        StrategyMain.main(args);

        System.out.println("\nПаттерн: chain");
        ChainMain.main(args);

        System.out.println("\nПаттерн: builder");
        BuilderMain.main(args);

        System.out.println("\nПаттерн: proxy");
        ProxyMain.main(args);

        System.out.println("\nПаттерн: decorator");
        DecoratorMain.main(args);

        System.out.println("\nПаттерн: adapter");
        AdapterMain.main(args);
    }
}
