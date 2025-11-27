//Invoker

public class Waiter {


    Command command;

    Waiter(Command command){

        this.command=command;
    }

  public void placeOrder(){

        command.cook();
    }

}
