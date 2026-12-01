import java.util.Scanner;

public class SachGiaoKhoa extends Sach_t9
{
    private String tinhTrang;
    public SachGiaoKhoa()
    {
        super();
    }

    @Override
    public void nhap()
    {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tình trạng sách (mới / cũ): ");
        tinhTrang = scanner.nextLine();
    }

    @Override
    public void xuat()
    {
        super.xuat();
        System.out.printf(" | Tình trạng: %-8s | Thành tiền: %.2f\n", tinhTrang, thanhTien());
    }

    @Override
    public double thanhTien()
    {
        if (tinhTrang.equalsIgnoreCase("mới")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }
}