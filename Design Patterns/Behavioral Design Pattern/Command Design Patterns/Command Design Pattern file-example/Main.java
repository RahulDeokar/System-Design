public class Main {
    public static void main(String[] args) {


        FileReceiver file = new FileReceiver();


        Command openCommand = new OpenCommand(file);
        FileInvoker openInvoker = new FileInvoker(openCommand);
        openInvoker.execute();   // Output: Opening the file...


        Command writeCommand = new WriteCommand(file);
        FileInvoker writeInvoker = new FileInvoker(writeCommand);
        writeInvoker.execute();  // Output: Writing data to the file...


        Command closeCommand = new CloseCommand(file);
        FileInvoker closeInvoker = new FileInvoker(closeCommand);
        closeInvoker.execute();  // Output: Closing the file...

    }
}
