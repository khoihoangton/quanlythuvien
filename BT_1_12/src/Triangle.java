public class Triangle extends Shape {
    private int day;
    private int chieuCao;

    public Triangle(String mauSac, int day, int chieuCao) {
        super(mauSac);
        this.day = day;
        this.chieuCao = chieuCao;
    }

    @Override
    public double getArea() {
        return 0.5 * day * chieuCao;
    }
}