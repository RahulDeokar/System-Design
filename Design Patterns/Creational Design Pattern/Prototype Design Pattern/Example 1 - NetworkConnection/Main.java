public class Main {
    public static void main(String[] args) {

        NetworkConnection original = new NetworkConnection();
        
        original.setIp("192.168.0.1");

        System.out.println("\nOriginal Object:");
        original.showDetails();

        NetworkConnection cloned1 = original.clone();
        cloned1.setIp("10.0.0.1");

        NetworkConnection cloned2 = original.clone();
        cloned2.setIp("172.16.5.5");

        System.out.println("\nCloned Object 1:");
        cloned1.showDetails();

        System.out.println("\nCloned Object 2:");
        cloned2.showDetails();
    }
}
