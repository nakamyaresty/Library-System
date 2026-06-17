public class ShapeDemo {

    // Prints area of every shape using the SUPERCLASS reference (dynamic binding)
    // Java decides at runtime which getArea() to call — this is POLYMORPHISM
    public static void printAreas(Shape[] shapes) {
        System.out.println("\n--- Areas of all shapes ---");
        for (Shape s : shapes) {
            System.out.printf("%s  =>  Area = %.2f%n", s, s.getArea());
        }
    }

    // Returns the shape with the largest area
    public static Shape largest(Shape[] shapes) {
        Shape biggest = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > biggest.getArea()) {
                biggest = s;
            }
        }
        return biggest;
    }

    public static void main(String[] args) {

        // --- Create valid shapes ---
        Shape circle    = new Circle(5, "red", true);
        Shape rectangle = new Rectangle(4, 6, "blue", false);
        Shape triangle  = new Triangle(3, 4, 5, "green", true);

        Shape[] shapes = { circle, rectangle, triangle };

        // --- Print areas (uses dynamic binding / polymorphism) ---
        printAreas(shapes);

        // --- Find and print the largest shape ---
        Shape big = largest(shapes);
        System.out.println("\n--- Largest Shape ---");
        System.out.println(big);

        // --- Resize the circle by factor 2 ---
        System.out.println("\n--- After resizing Circle by factor 2 ---");
        circle.resize(2);
        System.out.printf("New Circle Area = %.2f%n", circle.getArea());

        // --- Catch an INVALID triangle (triangle inequality violated) ---
        System.out.println("\n--- Trying to create an invalid triangle (1, 2, 10) ---");
        try {
            Shape bad = new Triangle(1, 2, 10, "black", false);
        } catch (InvalidShapeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        // --- Catch an invalid resize factor ---
        System.out.println("\n--- Trying to resize with a negative factor ---");
        try {
            rectangle.resize(-3);
        } catch (InvalidShapeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        /*
         * WHY Shape IS ABSTRACT:
         * Shape is abstract because a plain "shape" has no specific dimensions —
         * you can't calculate the area of something that is neither a circle nor a
         * rectangle nor a triangle. Abstract forces every subclass to provide
         * its own getArea(), getPerimeter(), and resize().
         *
         * If you try:  Shape s = new Shape();
         * Java gives a compile error:
         *   "Shape is abstract; cannot be instantiated"
         *
         * DYNAMIC BINDING EXAMPLE:
         * In printAreas(), the variable 's' is of type Shape (superclass).
         * When we call s.getArea(), Java looks at the ACTUAL object at runtime.
         * If 's' holds a Circle, it runs Circle.getArea().
         * If 's' holds a Rectangle, it runs Rectangle.getArea().
         * This choosing at runtime is called DYNAMIC BINDING (polymorphism).
         *
         * CHECKED vs UNCHECKED:
         * InvalidShapeException extends RuntimeException → it is UNCHECKED.
         * We chose unchecked because invalid dimensions are a programming mistake,
         * not a recoverable situation the caller should be forced to handle every time.
         */
    }
}