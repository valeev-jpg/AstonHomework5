package adapter;

public class AdapterMain {
    public static void main(String[] args) {
        NewPrinter printer = new PrinterAdapter(new OldPrinter());
        printer.print("Документ напечатан");
    }
}
