public class WriteCommand implements Command {
    private FileReceiver file;

    public WriteCommand(FileReceiver file) {
        this.file = file;
    }

    public void execute() {
        file.write();
    }
}
