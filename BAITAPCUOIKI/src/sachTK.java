import java.time.LocalDate;

public class sachTK extends sach_ck {
    private double thue;

    public sachTK() {}

    public sachTK(String maSach, String tenSach, String nhaXuatBan,
                  LocalDate ngayNhap, double donGia, int soLuong,
                  double thue) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() { return thue; }
    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am.");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return super.toString() + " | STK | " + thue;
    }

    @Override
    public String toFileString() {
        return "STK|" + getMaSach() + "|" + getTenSach() + "|" + getNhaXuatBan() + "|"
                + getNgayNhap() + "|" + getDonGia() + "|" + getSoLuong() + "|" + thue;
    }
}