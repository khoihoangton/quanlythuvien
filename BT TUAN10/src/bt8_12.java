import java.util.ArrayList;
import java.util.Scanner;

public class bt8_12 {
    public static void nhapDanhSach(ArrayList<Sach_8_12> danhSachSach, Scanner scanner) {
        System.out.print("Nhập số lượng sách cần thêm: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhập thông tin cho cuốn sách thứ " + (i + 1) + ":");
            System.out.print("Chọn loại sách (1 - Sách giáo khoa, 2 - Sách tham khảo): ");
            int chon = scanner.nextInt();
            scanner.nextLine();

            Sach_8_12 sach;
            if (chon == 1) {
                sach = new SachGiaoKhoa_8_12();
            } else {
                sach = new SachThamKhao_8_12();
            }
            sach.nhap();
            danhSachSach.add(sach);
        }
    }

    public static void xuatDanhSach(ArrayList<Sach_8_12> danhSachSach) {
        System.out.println("\n=== DANH SÁCH CÁC LOẠI SÁCH ===");
        for (Sach_8_12 s : danhSachSach) {
            s.xuat();
        }
    }

    public static void tinhTongThanhTien(ArrayList<Sach_8_12> danhSachSach) {
        double tongTienSGK = 0;
        double tongTienSTK = 0;
        for (Sach_8_12 s : danhSachSach) {
            if (s instanceof SachGiaoKhoa_8_12) {
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao_8_12) {
                tongTienSTK += s.tinhThanhTien();
            }
        }
        System.out.println("\n=== TỔNG THÀNH TIỀN CHO TỪNG LOẠI ===");
        System.out.printf("Tổng thành tiền Sách giáo khoa: %.2f\n", tongTienSGK);
        System.out.printf("Tổng thành tiền Sách tham khảo: %.2f\n", tongTienSTK);
    }

    public static void tinhTBCDonGiaSTK(ArrayList<Sach_8_12> danhSachSach) {
        double tongDonGiaSTK = 0;
        int demSTK = 0;
        for (Sach_8_12 s : danhSachSach) {
            if (s instanceof SachThamKhao_8_12) {
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }
        System.out.println("\n=== TRUNG BÌNH CỘNG ĐƠN GIÁ SÁCH THAM KHẢO ===");
        if (demSTK > 0) {
            System.out.printf("Trung bình cộng đơn giá sách tham khảo: %.2f\n", (tongDonGiaSTK / demSTK));
        } else {
            System.out.println("Không có sách tham khảo nào trong danh sách.");
        }
    }

    public static void timSachGiaoKhoaTheoNXB(ArrayList<Sach_8_12> danhSachSach, Scanner scanner) {
        System.out.println("\n=== TÌM SÁCH GIÁO KHOA THEO NHÀ XUẤT BẢN ===");
        System.out.print("Nhập tên nhà xuất bản cần tìm: ");
        String nxbX = scanner.nextLine();
        System.out.println("Danh sách sách giáo khoa của NXB '" + nxbX + "':");
        boolean found = false;
        for (Sach_8_12 s : danhSachSach) {
            if (s instanceof SachGiaoKhoa_8_12 && s.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                s.xuat();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sách giáo khoa nào của nhà xuất bản này.");
        }
    }
    public static void tinhTongTatCaSach(ArrayList<Sach_8_12> danhSachSach) {
        double tongTatCa = 0;
        for (Sach_8_12 s : danhSachSach) {
            tongTatCa += s.tinhThanhTien();
        }
        System.out.println("\n=== TỔNG TIỀN TẤT CẢ CÁC CUỐN SÁCH ===");
        System.out.printf("Tổng thành tiền tất cả sách: %.2f\n", tongTatCa);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Sach_8_12> danhSachSach = new ArrayList<>();
        nhapDanhSach(danhSachSach, scanner);
        xuatDanhSach(danhSachSach);
        tinhTongThanhTien(danhSachSach);
        tinhTBCDonGiaSTK(danhSachSach);
        timSachGiaoKhoaTheoNXB(danhSachSach, scanner);
        tinhTongTatCaSach(danhSachSach);
        scanner.close();
    }
}