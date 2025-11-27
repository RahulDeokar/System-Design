public class NetworkConnection implements Cloneable {

    private String ip;
    private String impData;

    public NetworkConnection() {
        System.out.println("Fetching data from network (slow operation)...");
        this.impData = "Important Network Configurations";
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void showDetails() {
        System.out.println("IP: " + ip);
        System.out.println("Data: " + impData);
    }

    @Override
    public NetworkConnection clone() {
        try {
            return (NetworkConnection) super.clone();
        }
         catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning failed");
        }
    }
}
