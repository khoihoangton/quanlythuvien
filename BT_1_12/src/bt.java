import java.util.ArrayList;
class QuanLyHinh {
    ArrayList<Shape> danhSach = new ArrayList<>();
    void themHinh(Shape hinh) {
        danhSach.add(hinh);
    }
    void hienThiTatCa() {
        for (int i = 0; i < danhSach.size(); i++) {
            Shape hinh = danhSach.get(i);
            System.out.println("Mau: " + hinh.getMauSac() + " - Dien tich: " + hinh.getArea());
        }
    }
    double tinhTongDienTich() {
        double tong = 0;
        for (int i = 0; i < danhSach.size(); i++) {
            tong += danhSach.get(i).getArea();
        }
        return tong;
    }
}
public class bt {
    public static void main(String[] args) {
        QuanLyHinh quanLy = new QuanLyHinh();
        quanLy.themHinh(new Rectangle("Do", 5, 4));
        quanLy.themHinh(new Triangle("Xanh", 6, 4));
        quanLy.themHinh(new Rectangle("Vang", 10, 3));
        quanLy.themHinh(new Triangle("Xanh la", 5, 5));
        quanLy.hienThiTatCa();
        System.out.println("Tong dien tich: " + quanLy.tinhTongDienTich());
    }
}