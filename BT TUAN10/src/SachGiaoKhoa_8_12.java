import java.util.Scanner;

public class SachGiaoKhoa_8_12 extends Sach_8_12 {
    private String tinhTrang;

    public SachGiaoKhoa_8_12() {
        super();
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tình trạng sách (mới / cũ): ");
        tinhTrang = scanner.nextLine();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Tình trạng: %-8s\n", tinhTrang);
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang != null && tinhTrang.equalsIgnoreCase("mới")) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }
}