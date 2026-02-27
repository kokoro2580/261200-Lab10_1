public class Main {
    public static void main(String[] args) {
        Shape shape1 = ShapeFactory.getShape(ShapeFactory.TYPE_TRIANGLE);
        shape1.draw();
        System.out.println(ShapeFactory.AmountOfTriangle);
        Shape shape2 = ShapeFactory.getShape(ShapeFactory.TYPE_TRIANGLE);
        shape2.draw();
        System.out.println(ShapeFactory.AmountOfTriangle);
        Shape shape3 = ShapeFactory.getShape(ShapeFactory.TYPE_CIRCLE);
        shape3.draw();
        System.out.println(ShapeFactory.AmountOfCircle);
        Shape shape4 = ShapeFactory.getShape(ShapeFactory.TYPE_CIRCLE);
        shape4.draw();
        System.out.println(ShapeFactory.AmountOfCircle);
        Shape shape5 = ShapeFactory.getShape(ShapeFactory.TYPE_ELLIPSE);
        shape5.draw();
        System.out.println(ShapeFactory.AmountOfEllipse);
        Shape shape6 = ShapeFactory.getShape(ShapeFactory.TYPE_ELLIPSE);
        shape6.draw();
        System.out.println(ShapeFactory.AmountOfEllipse);
        System.out.println(ShapeFactory.AmountOfShape);
    }
}