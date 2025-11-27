public class Main {
    public static void main(String[] args) {
        
        Document doc1 = new PDFDocument(new WindowsViewer());
        doc1.display(); // Viewing PDF on Windows

        Document doc2 = new WordDocument(new LinuxViewer());
        doc2.display(); // Viewing Word on Linux
    }
}
