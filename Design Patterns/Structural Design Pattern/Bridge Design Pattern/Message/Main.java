public class Main {
    public static void main(String[] args) {

        MessageSender email = new EmailSender();

       Notification errorViaEmail = new ErrorNotification(email);

        errorViaEmail.notifyUser("Database down!");

//===============================================================

        MessageSender sms = new SMSSender();

        Notification infoViaSMS = new InfoNotification(sms);

        infoViaSMS.notifyUser("Server started!");


//===============================================================

        Notification errorViaSMS = new ErrorNotification(sms);

        errorViaSMS.notifyUser("Memory leak detected!");
    }
}
