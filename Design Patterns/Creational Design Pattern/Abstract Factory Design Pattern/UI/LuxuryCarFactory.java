class LuxuryCarFactory implements CarComponentFactory {
   
    @Override
    public Engine createEngine() {
        return new LuxuryEngine();
    }

    @Override
    public Wheel createWheel() {
        return new LuxuryWheel();
    }
    
}