import strategy.StrategyMain;
import chain.ChainMain;
import builder.BuilderMain;
import proxy.ProxyMain;
import decorator.DecoratorMain;
import adapter.AdapterMain;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Паттерн: strategy ===");
        StrategyMain.main(args);

        System.out.println("\n=== Паттерн: chain ===");
        ChainMain.main(args);

        System.out.println("\n=== Паттерн: builder ===");
        BuilderMain.main(args);

        System.out.println("\n=== Паттерн: proxy ===");
        ProxyMain.main(args);

        System.out.println("\n=== Паттерн: decorator ===");
        DecoratorMain.main(args);

        System.out.println("\n=== Паттерн: adapter ===");
        AdapterMain.main(args);
    }
}
