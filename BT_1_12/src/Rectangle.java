public class Rectangle extends Shape {
    private int chieuDai;
    private int chieuRong;

    public Rectangle(String mauSac, int chieuDai, int chieuRong) {
        super(mauSac);
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    @Override
    public double getArea() {
        return (double) chieuDai * chieuRong;
    }
}