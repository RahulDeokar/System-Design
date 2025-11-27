public abstract class User {

    protected ChatMediator chatmediator;
    protected String name;

    User(ChatMediator mediator , String name){

        this.chatmediator=mediator;
        this.name=name;
    }

    public abstract void send(String msg) ;

    public abstract void receive(String msg);

}
