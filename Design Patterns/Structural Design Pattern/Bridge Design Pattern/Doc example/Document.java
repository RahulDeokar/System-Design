abstract class Document {
    
    protected Viewer viewer;

    public Document(Viewer viewer) {
        this.viewer = viewer;
    }

    abstract void display();
}
