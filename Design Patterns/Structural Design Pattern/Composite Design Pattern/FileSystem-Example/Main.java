public class Main {
    public static void main(String[] args) {

        // Leaf files
        File file1 = new File("file1.txt", 10);
        File file2 = new File("file2.jpg", 20);

        // Sub-folder
        Folder subFolder = new Folder("Images");
        
        File file3 = new File("image1.png", 15);
        File file4 = new File("image2.png", 25);
        subFolder.addItem(file3);
        subFolder.addItem(file4);

        // Root folder
        Folder root = new Folder("Root");
        root.addItem(file1);
        root.addItem(file2);
        root.addItem(subFolder);

        // Show all details
        root.showDetails();
    }
}
