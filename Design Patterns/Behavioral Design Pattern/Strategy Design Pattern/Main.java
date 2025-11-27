public class Main {

    public static void main(String[]args){


        Strategy strategy1=new addOperation() ;

        Context context1=new Context(strategy1);
        context1.execute(12,2);


        Strategy strategy2=new substractOperation() ;

        Context context2=new Context(strategy2);
        context2.execute(12,2);


    }
}
