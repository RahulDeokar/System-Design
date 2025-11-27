class PDFDocument extends Document {
    public PDFDocument(Viewer viewer) {
        super(viewer);
    }

    public void display() {
        viewer.render("PDF");
    }
}