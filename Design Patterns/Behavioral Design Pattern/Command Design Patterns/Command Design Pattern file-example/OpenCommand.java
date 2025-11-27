public class OpenCommand implements Command {
    private FileReceiver file;

    public OpenCommand(FileReceiver file) {
        this.file = file;
    }

    public void execute() {
        file.open();
    }
}
