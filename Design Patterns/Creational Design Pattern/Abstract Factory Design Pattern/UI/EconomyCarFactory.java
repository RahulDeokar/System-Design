
class EconomyCarFactory implements CarComponentFactory {
  
    @Override
    public Engine createEngine() {
        return new EconomyEngine();
    }

    @Override
    public Wheel createWheel() {
        return new EconomyWheel();
    }
    
}