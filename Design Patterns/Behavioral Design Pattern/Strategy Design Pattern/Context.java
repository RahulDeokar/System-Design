public class Context {

    public Strategy strategy;

    Context(Strategy strategy){
        this.strategy=strategy;
    }

    public void execute(int a,int b){

        strategy.doOperation(a,b);
    }
}
