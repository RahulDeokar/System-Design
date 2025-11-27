public class MediatorApplication {


    public static void main(String[] args) {
        // Create mediator
        ChatMediator mediator = new ChatMediatorImpl();

        // Create users and register them with the mediator
        User user1 = new UserImpl(mediator, "Alice");
        User user2 = new UserImpl(mediator, "Bob");
        User user3 = new UserImpl(mediator, "Charlie");
        User user4 = new UserImpl(mediator, "Diana");

        // Add users to the mediator
        mediator.addUser(user1);
        mediator.addUser(user2);
        mediator.addUser(user3);
        mediator.addUser(user4);

        // One user sends a message to all others
        user1.send("Hello, everyone!");

        System.out.println("========================================");

        user2.send("Good Afternoon 22-06-2025 , 1:13 PM ");
    }
}