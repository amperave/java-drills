package drills.week1;

public class Day2 {
    static void main() {
        Circle circle = new Circle(2);
        Square square = new Square(3);
        IO.println(Shape.getArea(circle));
        IO.println(Shape.getArea(square));
        IO.println(circle.getDoubleArea());
        IO.println(square.getDoubleArea());
    }

    public sealed interface Shape permits Circle, Square {
        static double getArea(Shape shape) {
            return switch (shape) {
                case Circle c -> 2  * Math.PI * c.radius() * c.radius();
                case Square s -> s.sideLength();
            };
        }

        default double getDoubleArea() {
            return 2 * getArea(this);
        }
    }

    record Circle(double radius) implements Shape {
    }

    record Square(double sideLength) implements Shape {
    }

//    record Triangle(double base, double height) implements Shape {
//    }
}