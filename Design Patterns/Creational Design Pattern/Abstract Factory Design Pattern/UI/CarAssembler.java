public class CarAssembler {
    private final Engine engine;
    private final Wheel wheel;

    public CarAssembler(CarComponentFactory factory) {
        this.engine = factory.createEngine();
        this.wheel = factory.createWheel();
    }

    public void assembleCar() {
        System.out.println("Assembling a new car...");
        engine.start();
        wheel.rotate();
        System.out.println("Car assembly complete!");
    }
}
