import java.util.Scanner;

public class SachThamKhao_8_12 extends Sach_8_12 {
    private double thue;

    public SachThamKhao_8_12() {
        super();
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tiền thuế: ");
        thue = scanner.nextDouble();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Thuế: %-10.2f\n", thue);
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }
}