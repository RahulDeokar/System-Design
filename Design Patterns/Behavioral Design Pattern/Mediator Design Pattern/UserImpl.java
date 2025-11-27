public class UserImpl extends User {

    UserImpl(ChatMediator mediator, String name) {
        super(mediator, name);
    }


    @Override
    public void send(String msg) {

        System.out.println(this.name+" Sending message : "+msg);
        chatmediator.sendMessage(msg,this);
    }

    @Override
    public void receive(String msg) {
        System.out.println(this.name+" Received message : "+msg);


    }
}



