class ErrorNotification extends Notification {
    
    public ErrorNotification(MessageSender sender) {
        super(sender);
    }

    public void notifyUser(String message) {
        sender.send("[ERROR] " + message);
    }
}
