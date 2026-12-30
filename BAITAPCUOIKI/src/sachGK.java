import java.time.LocalDate;

public class sachGK extends sach_ck {
    private String tinhtrang;

    public sachGK() {}

    public sachGK(String maSach, String tenSach, String nhaXuatBan,
                  LocalDate ngayNhap, double donGia, int soLuong,
                  String tinhtrang) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        this.tinhtrang = tinhtrang;
    }

    public String getTinhTrang() { return tinhtrang; }
    public void setTinhTrang(String tinhtrang) { this.tinhtrang = tinhtrang; }

    @Override
    public double tinhThanhTien() {
        if ("cu".equalsIgnoreCase(tinhtrang) || "cũ".equalsIgnoreCase(tinhtrang)) {
            return getSoLuong() * getDonGia() * 0.5;
        }
        return getSoLuong() * getDonGia();
    }

    @Override
    public String toString() {
        return super.toString() + " | SGK | " + tinhtrang;
    }

    @Override
    public String toFileString() {
        return "SGK|" + getMaSach() + "|" + getTenSach() + "|" + getNhaXuatBan() + "|"
                + getNgayNhap() + "|" + getDonGia() + "|" + getSoLuong() + "|" + tinhtrang;
    }
}