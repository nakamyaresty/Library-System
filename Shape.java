// Abstract class - cannot be created directly (new Shape() would cause an error)
// It is a "blueprint" that Circle, Rectangle, Triangle must follow
public abstract class Shape {

    protected String color;
    protected boolean filled;

    // Default constructor
    public Shape() {
        this.color = "white";
        this.filled = false;
    }

    // Constructor with values
    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    // Abstract methods - every subclass MUST override these
    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void resize(double factor);

    // A concrete method all subclasses share
    @Override
    public String toString() {
        return "Color: " + color + ", Filled: " + filled;
    }
}