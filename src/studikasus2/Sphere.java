package studikasus2;


public class Sphere extends Shape {
    private double radius; // radius dalam satuan feet

    public Sphere(double r) {
        super("Sphere"); // Memanggil constructor kelas induk (Shape)
        radius = r;
    }

    public double area() {
        return 4 * Math.PI * radius * radius;
    }

    public String toString() {
        return super.toString() + " of radius " + radius;
    }
}