public class MakeBurgerCommand implements Command {

    Chef chef;

    MakeBurgerCommand(Chef chef){
        this.chef=chef;
    }

    @Override
    public void cook() {
        chef.makeBurger();
    }
}
