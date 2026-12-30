import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public abstract class sach_ck implements IThanhtien {
    public static final DateTimeFormatter DINH_DANG_NGAY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private LocalDate ngayNhap;
    private double donGia;
    private int soLuong;

    public sach_ck() {}

    public sach_ck(String maSach, String tenSach, String nhaXuatBan,
                   LocalDate ngayNhap, double donGia, int soLuong) {
        kiemTraDuLieuChung(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        this.maSach = maSach.trim();
        this.tenSach = tenSach.trim();
        this.nhaXuatBan = nhaXuatBan.trim();
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong.");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten sach khong duoc de trong.");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc de trong.");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public LocalDate getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(LocalDate ngayNhap) {
        if (ngayNhap == null || ngayNhap.getYear() < 1900 || ngayNhap.getYear() > LocalDate.now().getYear()) {
            throw new IllegalArgumentException("Ngay nhap khong hop le.");
        }
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0.");
        }
        this.soLuong = soLuong;
    }

    public static void kiemTraDuLieuChung(String ma, String ten, String nxb,
                                          LocalDate ngay, double gia, int sl) {
        if (ma == null || ma.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong.");
        }
        if (ten == null || ten.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten sach khong duoc de trong.");
        }
        if (nxb == null || nxb.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc de trong.");
        }
        if (ngay == null || ngay.getYear() < 1900 || ngay.getYear() > LocalDate.now().getYear()) {
            throw new IllegalArgumentException("Nam nhap khong hop le.");
        }
        if (gia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am.");
        }
        if (sl <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0.");
        }
    }

    public static sach_ck nhapThongTin(Scanner nhap, int loai) {
        System.out.print("Ma sach: ");
        String ma = nhap.nextLine().trim();
        System.out.print("Ten sach: ");
        String ten = nhap.nextLine().trim();
        System.out.print("Nha xuat ban: ");
        String nxb = nhap.nextLine().trim();
        System.out.print("Ngay nhap (dd/MM/yyyy): ");
        LocalDate ngay = LocalDate.parse(nhap.nextLine().trim(), DINH_DANG_NGAY);
        System.out.print("Don gia: ");
        double gia = Double.parseDouble(nhap.nextLine().trim());
        System.out.print("So luong: ");
        int sl = Integer.parseInt(nhap.nextLine().trim());
        kiemTraDuLieuChung(ma, ten, nxb, ngay, gia, sl);

        if (loai == 1) {
            System.out.print("Tinh trang (moi / cu): ");
            String tt = nhap.nextLine().trim();
            return new sachGK(ma, ten, nxb, ngay, gia, sl, tt);
        }
        System.out.print("Thue: ");
        double thue = Double.parseDouble(nhap.nextLine().trim());
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am.");
        }
        return new sachTK(ma, ten, nxb, ngay, gia, sl, thue);
    }

    @Override
    public String toString() {
        String ngayHienThi = (ngayNhap != null) ? ngayNhap.format(DINH_DANG_NGAY) : "";
        return maSach + " | " + tenSach + " | " + nhaXuatBan + " | "
                + ngayHienThi + " | " + donGia + " | " + soLuong + " | " + tinhThanhTien();
    }

    public abstract String toFileString();
}