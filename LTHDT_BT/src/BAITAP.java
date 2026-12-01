import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

// 1. Lớp cơ sở (Superclass): CANDIDATE
class CANDIDATE {
    protected String CandidateCode;
    protected String Hoten;
    protected Date NgaySinh;
    protected String DiChi;
    protected String QueQuan;
    protected String SoDienThoai;
    protected String Email;
    protected Scanner sc = new Scanner(System.in);

    public CANDIDATE() {
    }

    public CANDIDATE(String candidateCode, String hoten, Date ngaySinh, String diChi,
                     String queQuan, String soDienThoai, String email) {
        super();
        CandidateCode = candidateCode;
        Hoten = hoten;
        NgaySinh = ngaySinh;
        DiChi = diChi;
        QueQuan = queQuan;
        SoDienThoai = soDienThoai;
        Email = email;
    }

    public String getCandidateCode() { return CandidateCode; }
    public void setCandidateCode(String candidateCode) { CandidateCode = candidateCode; }

    public String getHoten() { return Hoten; }
    public void setHoten(String hoten) { Hoten = hoten; }

    public Date getNgaySinh() { return NgaySinh; }
    public void setNgaySinh(Date ngaySinh) { NgaySinh = ngaySinh; }

    public String getDiChi() { return DiChi; }
    public void setDiChi(String diChi) { DiChi = diChi; }

    public String getQueQuan() { return QueQuan; }
    public void setQueQuan(String queQuan) { QueQuan = queQuan; }

    public String getSoDienThoai() { return SoDienThoai; }
    public void setSoDienThoai(String soDienThoai) { SoDienThoai = soDienThoai; }

    public String getEmail() { return Email; }
    public void setEmail(String email) { Email = email; }

    public void Nhap() {
        System.out.print("Nhap ma ung cu vien: ");
        this.CandidateCode = sc.nextLine();
        System.out.print("Nhap ho va ten: ");
        this.Hoten = sc.nextLine();
        try {
            SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
            System.out.print("Nhap ngay thang nam sinh (dd/MM/yyyy): ");
            this.NgaySinh = d.parse(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Loi dinh dang ngay sinh!");
        }
        System.out.print("Nhap dia chi thuong tru: ");
        this.DiChi = sc.nextLine();
        System.out.print("Nhap que quan: ");
        this.QueQuan = sc.nextLine();
        System.out.print("Nhap so dien thoai: ");
        this.SoDienThoai = sc.nextLine();
        System.out.print("Nhap dia chi email: ");
        this.Email = sc.nextLine();
    }

    public void Xuat() {
        SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Ma ung cu vien: " + this.CandidateCode);
        System.out.println("Ho va ten: " + this.Hoten);
        System.out.println("Ngay sinh: " + (this.NgaySinh != null ? d.format(this.NgaySinh) : ""));
        System.out.println("Dia chi thuong tru: " + this.DiChi);
        System.out.println("Que quan: " + this.QueQuan);
        System.out.println("So dien thoai: " + this.SoDienThoai);
        System.out.println("Email: " + this.Email);
    }
}

// 2. Lớp con (Subclass): EXPERIENCE - Ứng viên có kinh nghiệm
class EXPERIENCE extends CANDIDATE {
    private int SoNamKinhNghiem;
    private String Kynang;
    private String NoiLamViec;

    public EXPERIENCE() {
        super();
    }

    public EXPERIENCE(String candidateCode, String hoten, Date ngaySinh, String diChi,
                      String queQuan, String soDienThoai, String email,
                      int SoNamKinhNghiem, String Kynang, String NoiLamViec) {
        super(candidateCode, hoten, ngaySinh, diChi, queQuan, soDienThoai, email);
        this.SoNamKinhNghiem = SoNamKinhNghiem;
        this.Kynang = Kynang;
        this.NoiLamViec = NoiLamViec;
    }

    public int getSoNamKinhNghiem() { return SoNamKinhNghiem; }
    public void setSoNamKinhNghiem(int soNamKinhNghiem) { SoNamKinhNghiem = soNamKinhNghiem; }

    public String getKynang() { return Kynang; }
    public void setKynang(String kynang) { Kynang = kynang; }

    public String getNoiLamViec() { return NoiLamViec; }
    public void setNoiLamViec(String noiLamViec) { NoiLamViec = noiLamViec; }

    @Override
    public void Nhap() {
        super.Nhap();
        System.out.print("Nhap so nam kinh nghiem: ");
        this.SoNamKinhNghiem = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap ky nang chuyen mon (Java, .Net, C, Android, iOS...): ");
        this.Kynang = sc.nextLine();
        System.out.print("Nhap noi lam viec gan day nhat: ");
        this.NoiLamViec = sc.nextLine();
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("So nam kinh nghiem: " + this.SoNamKinhNghiem);
        System.out.println("Ky nang chuyen mon: " + this.Kynang);
        System.out.println("Noi lam viec gan day nhat: " + this.NoiLamViec);
    }
}

// 3. Lớp con (Subclass): FRESHER - Ứng viên mới tốt nghiệp
class FRESHER extends CANDIDATE {
    private Date ThoiDiemTotNghiep;
    private String XepLoai;
    private String TruongTotNghiep;

    public FRESHER() {
        super();
    }

    public FRESHER(String candidateCode, String hoten, Date ngaySinh, String diChi,
                   String queQuan, String soDienThoai, String email,
                   Date thoiDiemTotNghiep, String xepLoai, String truongTotNghiep) {
        super(candidateCode, hoten, ngaySinh, diChi, queQuan, soDienThoai, email);
        this.ThoiDiemTotNghiep = thoiDiemTotNghiep;
        this.XepLoai = xepLoai;
        this.TruongTotNghiep = truongTotNghiep;
    }

    public Date getThoiDiemTotNghiep() { return ThoiDiemTotNghiep; }
    public void setThoiDiemTotNghiep(Date thoiDiemTotNghiep) { ThoiDiemTotNghiep = thoiDiemTotNghiep; }

    public String getXepLoai() { return XepLoai; }
    public void setXepLoai(String xepLoai) { XepLoai = xepLoai; }

    public String getTruongTotNghiep() { return TruongTotNghiep; }
    public void setTruongTotNghiep(String truongTotNghiep) { TruongTotNghiep = truongTotNghiep; }

    @Override
    public void Nhap() {
        super.Nhap();
        try {
            SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
            System.out.print("Nhap thoi diem tot nghiep (dd/MM/yyyy): ");
            this.ThoiDiemTotNghiep = d.parse(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Loi dinh dang thoi diem tot nghiep!");
        }
        System.out.print("Nhap xep loai tot nghiep: ");
        this.XepLoai = sc.nextLine();
        System.out.print("Nhap truong tot nghiep: ");
        this.TruongTotNghiep = sc.nextLine();
    }

    @Override
    public void Xuat() {
        super.Xuat();
        SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Thoi diem tot nghiep: " + (this.ThoiDiemTotNghiep != null ? d.format(this.ThoiDiemTotNghiep) : ""));
        System.out.println("Xep loai tot nghiep: " + this.XepLoai);
        System.out.println("Truong tot nghiep: " + this.TruongTotNghiep);
    }
}

// 4. Lớp con (Subclass): INTERN - Sinh viên thực tập
class INTERN extends CANDIDATE {
    private String NganhHoc;
    private String HocKy;
    private String Truong;
    private Date NgayDuKienTN;

    public INTERN() {
        super();
    }

    public INTERN(String candidateCode, String hoten, Date ngaySinh, String diChi,
                  String queQuan, String soDienThoai, String email,
                  String nganhHoc, String hocKy, String truong, Date ngayDuKienTN) {
        super(candidateCode, hoten, ngaySinh, diChi, queQuan, soDienThoai, email);
        this.NganhHoc = nganhHoc;
        this.HocKy = hocKy;
        this.Truong = truong;
        this.NgayDuKienTN = ngayDuKienTN;
    }

    public String getNganhHoc() { return NganhHoc; }
    public void setNganhHoc(String nganhHoc) { NganhHoc = nganhHoc; }

    public String getHocKy() { return HocKy; }
    public void setHocKy(String hocKy) { HocKy = hocKy; }

    public String getTruong() { return Truong; }
    public void setTruong(String truong) { Truong = truong; }

    public Date getNgayDuKienTN() { return NgayDuKienTN; }
    public void setNgayDuKienTN(Date ngayDuKienTN) { NgayDuKienTN = ngayDuKienTN; }

    @Override
    public void Nhap() {
        super.Nhap();
        System.out.print("Nhap chuyen nganh dang hoc: ");
        this.NganhHoc = sc.nextLine();
        System.out.print("Nhap hoc ky dang hoc: ");
        this.HocKy = sc.nextLine();
        System.out.print("Nhap ten truong dang hoc: ");
        this.Truong = sc.nextLine();
        try {
            SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
            System.out.print("Nhap ngay du kien tot nghiep (dd/MM/yyyy): ");
            this.NgayDuKienTN = d.parse(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Loi dinh dang ngay du kien tot nghiep!");
        }
    }

    @Override
    public void Xuat() {
        super.Xuat();
        SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Chuyen nganh dang hoc: " + this.NganhHoc);
        System.out.println("Hoc ky dang hoc: " + this.HocKy);
        System.out.println("Ten truong dang hoc: " + this.Truong);
        System.out.println("Ngay du kien tot nghiep: " + (this.NgayDuKienTN != null ? d.format(this.NgayDuKienTN) : ""));
    }
}

// 5. Lớp điều khiển chính: BAITAP (chứa hàm main)
public class BAITAP {

    public static void Menu() {
        Scanner sc = new Scanner(System.in);
        ArrayList<CANDIDATE> list = new ArrayList<>();
        int chon = 0;

        do {
            System.out.println("\n========= HE THONG QUAN LY UNG VIEN =========");
            System.out.println("1. Nhap ung vien co kinh nghiem (Experience)");
            System.out.println("2. Nhap ung vien moi tot nghiep (Fresher)");
            System.out.println("3. Nhap sinh vien thuc tap (Intern)");
            System.out.println("4. Xuat danh sach ung vien");
            System.out.println("0. Thoat");
            System.out.print("Moi ban chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    EXPERIENCE exp = new EXPERIENCE();
                    exp.Nhap();
                    list.add(exp);
                    break;
                case 2:
                    FRESHER fre = new FRESHER();
                    fre.Nhap();
                    list.add(fre);
                    break;
                case 3:
                    INTERN intern = new INTERN();
                    intern.Nhap();
                    list.add(intern);
                    break;
                case 4:
                    System.out.println("\n--- DANH SACH TAT CA UNG VIEN ---");
                    if (list.isEmpty()) {
                        System.out.println("Danh sach dang trong!");
                    } else {
                        for (CANDIDATE c : list) {
                            c.Xuat();
                            System.out.println("---------------------------------");
                        }
                    }
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    public static void main(String[] args) {
        Menu();
    }
}