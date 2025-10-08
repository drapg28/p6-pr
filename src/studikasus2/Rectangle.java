package studikasus2;

public class Rectangle extends Shape {
    private double length;
    private double width;

    /**
     * Constructor: Mengatur objek persegi panjang.
     * @param l Panjang.
     * @param w Lebar.
     */
    public Rectangle(double l, double w) {
        super("Rectangle"); // Memanggil constructor kelas induk (Shape)
        length = l;
        width = w;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return super.toString() + " of length " + length + " and width "
                + width;
    }
}
