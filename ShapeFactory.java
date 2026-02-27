public class ShapeFactory {
    public static final int TYPE_CIRCLE = 0;
    public static final int TYPE_TRIANGLE = 1;
    public static final int TYPE_ELLIPSE = 2;

    public static int AmountOfCircle;
    public static int AmountOfTriangle;
    public static int AmountOfEllipse;
    public static int AmountOfShape;

    public static Shape getShape(int shapeType) {
        if (AmountOfShape >= 5) {
            System.out.println("Shape Overload!!!");
            return null;
        }

        else if (shapeType == TYPE_CIRCLE) {
            if (AmountOfCircle < 2) {
                AmountOfShape++;
                AmountOfCircle++;
                return new Circle();
            }else{
                System.out.println("Circle Overload!!!");
                return null;
            }
        } else if (shapeType == TYPE_ELLIPSE) {
            if (AmountOfEllipse < 2) {
                AmountOfShape++;
                AmountOfEllipse++;
                return new Ellipse();
            } else {
                System.out.println("Ellipse Overload!!!");
                return null;
            }
        } else if (shapeType == TYPE_TRIANGLE) {
            if (AmountOfTriangle < 2) {
                AmountOfShape++;
                AmountOfTriangle++;
                return new Triangle();
            } else {
                System.out.println("Triangle Overload!!!");
                return null;
            }
        }
        return null;
    }
}
