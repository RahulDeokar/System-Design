public class Main {
    public static void main(String[] args) {
        MyDatabaseConnectionManager db1 = MyDatabaseConnectionManager.getInstance();
        MyDatabaseConnectionManager db2 = MyDatabaseConnectionManager.getInstance();

        db1.connect();

        System.out.println(db1 == db2); 

        // ===================================

         Printer p1 = Printer.getInstance();
        Printer p2 = Printer.getInstance();

        p1.printDocument("Invoice.pdf");

        System.out.println(p1 == p2);  // true → same instance
    }
}
