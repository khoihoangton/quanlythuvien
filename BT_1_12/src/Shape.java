public abstract class Shape {
    private String mauSac;

    public Shape(String mauSac) {
        this.mauSac = mauSac;
    }

    public String getMauSac() {
        return mauSac;
    }

    public abstract double getArea();
}