public class MakeFrenchFriesCommand implements Command {

    public Chef chef;

    MakeFrenchFriesCommand(Chef chef){
        this.chef=chef;
    }


    @Override
    public void cook() {
        chef.makeFrenchfries();
    }
}
