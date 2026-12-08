public class Rectangle {
    private double width;
    private double height;

    /**
     * Represents a rectangle with a width and height.
     */
    public Rectangle(double w,double h)

    /**
     * Constructs a rectangle with the given dimensions.
     *
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public double area(){
        return width * height;
    }

    /**
     * scales the rectangle
     * @param factor
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * Checks whether this rectangle has a larger area than another rectangle.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle has a larger area, false otherwise
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
