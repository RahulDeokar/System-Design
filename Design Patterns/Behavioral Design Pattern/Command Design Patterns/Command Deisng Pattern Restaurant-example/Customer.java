public class Customer {


    public static void main(String[]args){


        Chef chef=new Chef();

        MakeCoffeeCommand makecoffee=new MakeCoffeeCommand(chef);

        Waiter waiter=new Waiter(makecoffee);

        waiter.placeOrder();

    }
}
 