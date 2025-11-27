//Lazy Loading

public class MyDatabaseConnectionManager {

    private static MyDatabaseConnectionManager instance;

    private MyDatabaseConnectionManager() {

        System.out.println("DatabaseConnectionManager instance created");
    }

    public static  MyDatabaseConnectionManager getInstance() {
        if (instance == null) {

            synchronized(MyDatabaseConnectionManager.class){

              if (instance == null){
            instance = new MyDatabaseConnectionManager();

            }
        }
    }
        return instance;
    }

    public void connect() {
        System.out.println("Connecting to the database...");
    }

  
}
