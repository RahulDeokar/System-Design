public class Main {
    public static void main(String[] args) {

        Shape circleObject = new Circle("red");

        ShapeClient client = new ShapeClient(circleObject);

        Shape redCircle = client.createShape();

        redCircle.draw();
    }
}