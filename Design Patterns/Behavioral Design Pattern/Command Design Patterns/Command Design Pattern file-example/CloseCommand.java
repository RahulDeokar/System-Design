public class CloseCommand implements Command {
    private FileReceiver file;

    public CloseCommand(FileReceiver file) {
        this.file = file;
    }

    public void execute() {
        file.close();
    }
}
