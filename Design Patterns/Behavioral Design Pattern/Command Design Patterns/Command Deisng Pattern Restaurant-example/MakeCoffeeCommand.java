public class MakeCoffeeCommand implements  Command{


        public Chef chef;

        MakeCoffeeCommand (Chef chef){
        this.chef=chef;
    }


    @Override
    public void cook() {
        chef.makeCoffee();
    }
}
