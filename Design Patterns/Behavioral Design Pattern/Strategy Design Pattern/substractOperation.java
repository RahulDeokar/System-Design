public class substractOperation implements Strategy {

    @Override
    public void doOperation(int a, int b) {

        System.out.print("Subtraction of " + a + " and " + b + " is : " );
        System.out.println(a-b);

    }
}
