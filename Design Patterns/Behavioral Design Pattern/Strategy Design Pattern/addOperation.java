public class addOperation implements Strategy{


    @Override
    public void doOperation(int a, int b) {


        System.out.print("Addition of " +a +" and "+b+" is : ");
        System.out.println(a+b);

    }
}
