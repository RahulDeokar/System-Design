public class Main {
    public static void main(String[] args) {
        
        Address address = new Address.Builder()
                .setStreet("123 MG Road")
                .setCity("Pune")
               // .setState("Maharashtra")
                .setZipCode("411001")
                .build();

        System.out.println("Street: " + address.getStreet());
        System.out.println("City: " + address.getCity());
        System.out.println("State: " + address.getState());
        System.out.println("Zip Code: " + address.getZipCode());
    }
}
