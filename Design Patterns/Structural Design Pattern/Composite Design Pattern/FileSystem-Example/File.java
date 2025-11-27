public class File implements FileSystemItem {
    
    public String name;
    public String size;

    File(String name , int size){
     
        this.name=name;
        this.size=size;
    }

     @Override
    public void showDetails() {

        System.out.println("File: " + name + " [Size: " + size + "KB]");
    }

}
