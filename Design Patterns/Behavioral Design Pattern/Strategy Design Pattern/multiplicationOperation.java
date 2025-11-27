public class multiplicationOperation implements Strategy{

    @Override
    public void doOperation(int a, int b) {


        System.out.print("Multiplication of " +a +" and "+b+" is : "+a*b);
        System.out.println(a*b);

    }
}
