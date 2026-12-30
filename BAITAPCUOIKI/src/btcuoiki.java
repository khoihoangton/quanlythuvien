import java.io.IOException;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class btcuoiki {
    public static void main(String[] args) {
        Scanner nhap = new Scanner(System.in);
        DSSach ql = new DSSach();
        final String TEN_FILE = "SACH.TXT";

        while (true) {
            System.out.println("\n--- QUAN LY SACH ---");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach");
            System.out.println("4. Tim theo ma");
            System.out.println("5. Cap nhat theo ma");
            System.out.println("6. Xoa theo ma");
            System.out.println("7. Xuat SGK theo NXB");
            System.out.println("8. Tong thanh tien & thong ke");
            System.out.println("9. Trung binh don gia STK");
            System.out.println("10. Ghi file (" + TEN_FILE + ")");
            System.out.println("11. Doc file (" + TEN_FILE + ")");
            System.out.println("12. Sap xep theo thanh tien (tang/giam)");
            System.out.println("13. Loc sach theo nam nhap");
            System.out.println("14. Sach co don gia cao nhat");
            System.out.println("15. Loc sach theo khoang don gia");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            String chon = nhap.nextLine().trim();
            try {
                switch (chon) {
                    case "1":
                        ql.themSach(sach_ck.nhapThongTin(nhap, 1));
                        System.out.println("Da them SGK.");
                        break;
                    case "2":
                        ql.themSach(sach_ck.nhapThongTin(nhap, 2));
                        System.out.println("Da them STK.");
                        break;
                    case "3":
                        ql.hienThiDanhSach();
                        break;
                    case "4":
                        System.out.print("Nhap ma can tim: ");
                        System.out.println(ql.timTheoMa(nhap.nextLine().trim()));
                        break;
                    case "5":
                        System.out.print("Nhap ma can sua: ");
                        ql.capNhatTheoMa(nhap.nextLine().trim(), nhap);
                        System.out.println("Da cap nhat.");
                        break;
                    case "6":
                        System.out.print("Nhap ma can xoa: ");
                        ql.xoaTheoMa(nhap.nextLine().trim());
                        System.out.println("Da xoa.");
                        break;
                    case "7":
                        System.out.print("Nhap ten NXB: ");
                        ql.xuatSGKTheoNXB(nhap.nextLine().trim());
                        break;
                    case "8":
                        System.out.println("Tong thanh tien: " + ql.tongThanhTien());
                        ql.thongKeTongTienVaSoLuong();
                        break;
                    case "9":
                        System.out.println("TB don gia STK: " + ql.tinhTrungBinhDonGiaSTK());
                        break;
                    case "10":
                        ql.GhiFile(TEN_FILE);
                        System.out.println("Da ghi " + TEN_FILE);
                        break;
                    case "11":
                        ql.DocFile(TEN_FILE);
                        break;
                    case "12":
                        System.out.print("Chon (1: tang dan, 2: giam dan): ");
                        String kieuSapXep = nhap.nextLine().trim();
                        if ("1".equals(kieuSapXep)) {
                            ql.sapXepTheoThanhTien(true);
                            ql.hienThiDanhSach();
                        } else if ("2".equals(kieuSapXep)) {
                            ql.sapXepTheoThanhTien(false);
                            ql.hienThiDanhSach();
                        } else {
                            System.out.println("Lua chon sap xep khong hop le.");
                        }
                        break;
                    case "13":
                        System.out.print("Nhap nam nhap: ");
                        int nam = Integer.parseInt(nhap.nextLine().trim());
                        ql.locTheoNamNhap(nam);
                        break;
                    case "14":
                        ql.hienThiSachDonGiaCaoNhat();
                        break;
                    case "15":
                        System.out.print("Nhap gia toi thieu: ");
                        double giaMin = Double.parseDouble(nhap.nextLine().trim());
                        System.out.print("Nhap gia toi da: ");
                        double giaMax = Double.parseDouble(nhap.nextLine().trim());
                        ql.locTheoKhoangDonGia(giaMin, giaMax);
                        break;
                    case "0":
                        nhap.close();
                        return;
                    default:
                        System.out.println("Lua chon khong hop le.");
                }
            } catch (NoSuchElementException e) {
                System.out.println("Khong tim thay: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Loi dinh dang so: " + e.getMessage());
            } catch (DateTimeParseException e) {
                System.out.println("Loi dinh dang ngay (dung dd/MM/yyyy): " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi IO file: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Loi du lieu: " + e.getMessage());
            }
        }
    }
}