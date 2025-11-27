public class Main {
    public static void main(String[] args) {

        MouseListener listener = new MyMouseHandler();
        
        listener.mouseClick(); // Only this prints
        listener.mouseMove();  // Nothing happens
        listener.mouseDrag();  // Nothing happens
    }
}
