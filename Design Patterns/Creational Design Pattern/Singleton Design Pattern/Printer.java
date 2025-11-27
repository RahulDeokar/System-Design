public class Printer {

    private static final Printer instance = new Printer();

    private Printer() {
        System.out.println("Printer instance created");
    }

    public static Printer getInstance() {
        return instance;
    }

    public void printDocument(String document) {
        System.out.println("Printing: " + document);
    }
}
