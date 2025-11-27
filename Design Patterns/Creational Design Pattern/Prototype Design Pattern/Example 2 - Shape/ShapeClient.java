

public class ShapeClient {
    private Shape shapeCopy;

    public ShapeClient(Shape shapeCopy) {
        this.shapeCopy = shapeCopy;
    }

    public Shape createShape() {
        return shapeCopy.clone();
    }
}