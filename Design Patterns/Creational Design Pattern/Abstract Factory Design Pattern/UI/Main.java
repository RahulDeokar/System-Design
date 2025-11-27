public class Main {
    public static void main(String[] args) {

        buildCar("Economy");

        String configType = "Luxury";
        buildCar(configType);
    }

    private static void buildCar(String type) {
      
        System.out.println("\n--- Building " + type + " Car ---");

        CarComponentFactory factory = FactoryProducer.getFactory(type);

        CarAssembler assembler = new CarAssembler(factory);

        assembler.assembleCar();
    }
}
