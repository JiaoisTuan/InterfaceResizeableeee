

public abstract class Shape {
    private String color = "green";
    private boolean filled = true;

    public Shape() {
    }

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColor() {
        return color;
    }

    public boolean isFilled() {
        return filled;
    }

    public abstract double getArea(); // 🔥 bắt buộc

    @Override
    public String toString() {
        return "Shape color=" + color + ", filled=" + filled;
    }
}