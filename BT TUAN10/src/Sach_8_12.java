import java.util.Scanner;

public abstract class Sach_8_12 implements IThanhtien_8_12 {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach_8_12() {
    }

    public Sach_8_12(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public void nhap() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập mã sách: ");
        maSach = scanner.nextLine();
        System.out.print("Nhập ngày nhập (ngày/tháng/năm): ");
        ngayNhap = scanner.nextLine();
        System.out.print("Nhập đơn giá: ");
        donGia = scanner.nextDouble();
        System.out.print("Nhập số lượng: ");
        soLuong = scanner.nextInt();
        scanner.nextLine(); // Đọc bỏ dòng thừa
        System.out.print("Nhập nhà xuất bản: ");
        nhaXuatBan = scanner.nextLine();
    }

    public void xuat() {
        System.out.printf("Mã sách: %-10s | Ngày nhập: %-12s | Đơn giá: %-10.2f | Số lượng: %-5d | NXB: %-15s | Thành tiền: %-10.2f",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhThanhTien());
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }
}