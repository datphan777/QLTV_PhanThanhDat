import java.util.ArrayList;
abstract class Shape {
    private String color;
    public Shape(String color) {
        this.color = color;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public abstract double getArea();
}
class Rectangle extends Shape {
    private int length;
    private int width;
    public Rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }
    public int getLength() {
        return length;
    }
    public int getWidth() {
        return width;
    }
    @Override
    public double getArea() {
        return length * width;
    }
}
class Triangle extends Shape {
    private int base;
    private int height;
    public Triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }
    public int getBase() {
        return base;
    }
    public int getHeight() {
        return height;
    }
    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}
class ShapeManager {
    private ArrayList<Shape> shapes = new ArrayList<>();

    public void addShape(Shape s) {
        shapes.add(s);
    }

    public void displayAll() {
        if (shapes.isEmpty()) {
            System.out.println("Danh sách hình đang trống.");
            return;
        }
        for (int i = 0; i < shapes.size(); i++) {
            Shape s = shapes.get(i);
            if (s instanceof Rectangle) {
                Rectangle r = (Rectangle) s;
                System.out.println((i + 1) + ". Rectangle | Màu: " + r.getColor()
                        + " | Dài: " + r.getLength() + ", Rộng: " + r.getWidth()
                        + " | Diện tích: " + r.getArea());
            } else if (s instanceof Triangle) {
                Triangle t = (Triangle) s;
                System.out.println((i + 1) + ". Triangle | Màu: " + t.getColor()
                        + " | Đáy: " + t.getBase() + ", Cao: " + t.getHeight()
                        + " | Diện tích: " + t.getArea());
            } else {
                System.out.println((i + 1) + ". Shape | Màu: " + s.getColor()
                        + " | Diện tích: " + s.getArea());
            }
        }
    }

    public double calculateTotalArea() {
        double total = 0;
        for (Shape s : shapes) {
            total += s.getArea();
        }
        return total;
    }
}

public class bt {
    public static void main(String[] args) {
        ShapeManager manager = new ShapeManager();

        manager.addShape(new Rectangle("Đỏ", 4, 5));
        manager.addShape(new Triangle("Xanh", 4, 5));
        manager.addShape(new Rectangle("Vàng", 3, 6));

        System.out.println("=== DANH SÁCH CÁC HÌNH ===");
        manager.displayAll();

        System.out.println("---------------------------");
        System.out.println("Tổng diện tích tất cả các hình: " + manager.calculateTotalArea());
    }
}