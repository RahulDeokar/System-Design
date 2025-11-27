public class FactoryProducer {
    public static CarComponentFactory getFactory(String type) {

        if (type.equalsIgnoreCase("Economy")) {
            return new EconomyCarFactory();
        }
         else if (type.equalsIgnoreCase("Luxury")) {
            return new LuxuryCarFactory();
        }
        
        else {
            throw new IllegalArgumentException("Unknown car type: " + type);
        }
    }
}
