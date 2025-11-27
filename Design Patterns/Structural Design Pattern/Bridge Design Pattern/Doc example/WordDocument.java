class WordDocument extends Document {
    public WordDocument(Viewer viewer) {
        super(viewer);
    }

    public void display() {
        viewer.render("Word");
    }
}