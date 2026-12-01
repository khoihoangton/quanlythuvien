import java.util.Scanner;

public class SachThamKhao extends Sach_t9
{
    private double thue;

    public SachThamKhao()
    {
        super();
    }

    @Override
    public void nhap()
    {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tiền thuế: ");
        thue = scanner.nextDouble();
    }

    @Override
    public void xuat()
    {
        super.xuat();
        System.out.printf(" | Thuế: %-10.2f | Thành tiền: %.2f\n", thue, thanhTien());
    }

    @Override
    public double thanhTien()
    {
        return soLuong * donGia + thue;
    }
}