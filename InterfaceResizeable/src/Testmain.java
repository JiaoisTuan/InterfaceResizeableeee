
public class Testmain {
    public static void main(String[] args) {

        Shape[] shapes = new Shape[3];

        shapes[0] = new Circle(5);
        shapes[1] = new Rectangle(4, 6);
        shapes[2] = new  Square(3);

        for (Shape shape : shapes) {
            double before = shape.getArea();
            System.out.println("Diện tích trước: " + before);

            double percent = Math.random() * 100 + 1;

            ((Resizeable) shape).resize(percent);

            double after = shape.getArea();
            System.out.println("Tăng: " + percent + "%");
            System.out.println("Diện tích sau: " + after);
            System.out.println("--------------");
        }
    }
}