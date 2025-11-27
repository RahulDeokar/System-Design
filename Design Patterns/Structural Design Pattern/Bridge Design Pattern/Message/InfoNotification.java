class InfoNotification extends Notification {

    public InfoNotification(MessageSender sender) {
        
        super(sender);
    }

    public void notifyUser(String message) {
        sender.send("[INFO] " + message);
    }
}