public class Point3D extends Point2D {
    private double z;

    public Point3D() {
        super();          // x = 0, y = 0
        this.z = 0.0;
    }

    public Point3D(double x, double y, double z) {
        super(x, y);  // вызываем конструктор суперкласса Point2D
        this.z = z;
    }

    public double getZ() { return z; }
    public void setZ(double z) { this.z = z; }

    @Override
    public String toString() {
        return "{" + getX() + ";" + getY() + ";" + z + "}";
    }
}
