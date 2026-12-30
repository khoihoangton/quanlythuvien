import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DSSach {
    private ArrayList<sach_ck> dsSach = new ArrayList<>();

    public void themSach(sach_ck sachMoi) {
        if (sachMoi == null) {
            throw new IllegalArgumentException("Sach khong duoc null.");
        }
        if (timTheoMaCoTheNull(sachMoi.getMaSach()) != null) {
            throw new IllegalArgumentException("Ma sach da ton tai: " + sachMoi.getMaSach());
        }
        dsSach.add(sachMoi);
    }

    public void hienThiDanhSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (sach_ck sach : dsSach) {
            System.out.println(sach);
        }
    }

    private sach_ck timTheoMaCoTheNull(String maCanTim) {
        if (maCanTim == null) return null;
        for (sach_ck sach : dsSach) {
            if (maCanTim.equalsIgnoreCase(sach.getMaSach())) {
                return sach;
            }
        }
        return null;
    }

    public sach_ck timTheoMa(String maCanTim) {
        sach_ck sach = timTheoMaCoTheNull(maCanTim);
        if (sach == null) {
            throw new NoSuchElementException("Khong tim thay sach co ma: " + maCanTim);
        }
        return sach;
    }

    public void xoaTheoMa(String maCanXoa) {
        sach_ck sach = timTheoMa(maCanXoa);
        dsSach.remove(sach);
    }

    public void capNhatTheoMa(String maCanSua, Scanner nhap) {
        sach_ck sach = timTheoMa(maCanSua);

        System.out.print("Ten sach moi: ");
        String ten = nhap.nextLine().trim();
        System.out.print("Nha xuat ban moi: ");
        String nxb = nhap.nextLine().trim();
        System.out.print("Ngay nhap moi (dd/MM/yyyy): ");
        LocalDate ngay = LocalDate.parse(nhap.nextLine().trim(), sach_ck.DINH_DANG_NGAY);
        System.out.print("Don gia moi: ");
        double gia = Double.parseDouble(nhap.nextLine().trim());
        System.out.print("So luong moi: ");
        int sl = Integer.parseInt(nhap.nextLine().trim());

        sach_ck.kiemTraDuLieuChung(sach.getMaSach(), ten, nxb, ngay, gia, sl);

        String ttMoi = null;
        double thueMoi = 0;

        if (sach instanceof sachGK) {
            System.out.print("Tinh trang moi (moi / cu): ");
            ttMoi = nhap.nextLine().trim();
            if (!"moi".equalsIgnoreCase(ttMoi) && !"mới".equalsIgnoreCase(ttMoi)
                    && !"cu".equalsIgnoreCase(ttMoi) && !"cũ".equalsIgnoreCase(ttMoi)) {
                throw new IllegalArgumentException("Tinh trang chi nhan moi hoac cu.");
            }
        } else if (sach instanceof sachTK) {
            System.out.print("Thue moi: ");
            thueMoi = Double.parseDouble(nhap.nextLine().trim());
            if (thueMoi < 0) {
                throw new IllegalArgumentException("Thue khong duoc am.");
            }
        }

        sach.setTenSach(ten);
        sach.setNhaXuatBan(nxb);
        sach.setNgayNhap(ngay);
        sach.setDonGia(gia);
        sach.setSoLuong(sl);

        if (sach instanceof sachGK) {
            ((sachGK) sach).setTinhTrang(ttMoi);
        } else if (sach instanceof sachTK) {
            ((sachTK) sach).setThue(thueMoi);
        }
    }

    public void xuatSGKTheoNXB(String nxbCanTim) {
        boolean coKetQua = false;
        for (sach_ck sach : dsSach) {
            if (sach instanceof sachGK && nxbCanTim.equalsIgnoreCase(sach.getNhaXuatBan())) {
                System.out.println(sach);
                coKetQua = true;
            }
        }
        if (!coKetQua) {
            System.out.println("Khong co sach giao khoa nao thuoc NXB: " + nxbCanTim);
        }
    }

    public double tongThanhTien() {
        double tong = 0;
        for (sach_ck sach : dsSach) {
            tong += sach.tinhThanhTien();
        }
        return tong;
    }

    public void thongKeTongTienVaSoLuong() {
        int slGK = 0, slTK = 0;
        double tienGK = 0, tienTK = 0;

        for (sach_ck sach : dsSach) {
            if (sach instanceof sachGK) {
                slGK += sach.getSoLuong();
                tienGK += sach.tinhThanhTien();
            } else if (sach instanceof sachTK) {
                slTK += sach.getSoLuong();
                tienTK += sach.tinhThanhTien();
            }
        }

        System.out.println("SGK -> So luong: " + slGK + " | Thanh tien: " + tienGK);
        System.out.println("STK -> So luong: " + slTK + " | Thanh tien: " + tienTK);
        System.out.println("Tong tat ca -> So luong: " + (slGK + slTK) + " | Thanh tien: " + (tienGK + tienTK));
    }

    public double tinhTrungBinhDonGiaSTK() {
        int dem = 0;
        double tongDonGia = 0;
        for (sach_ck sach : dsSach) {
            if (sach instanceof sachTK) {
                tongDonGia += sach.getDonGia();
                dem++;
            }
        }
        return dem == 0 ? 0 : tongDonGia / dem;
    }

    public void sapXepTheoThanhTien(boolean tangDan) {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        dsSach.sort((a, b) -> tangDan
                ? Double.compare(a.tinhThanhTien(), b.tinhThanhTien())
                : Double.compare(b.tinhThanhTien(), a.tinhThanhTien()));
        System.out.println(tangDan ? "Da sap xep thanh tien tang dan." : "Da sap xep thanh tien giam dan.");
    }

    public void locTheoNamNhap(int nam) {
        boolean coKetQua = false;
        for (sach_ck sach : dsSach) {
            if (sach.getNgayNhap() != null && sach.getNgayNhap().getYear() == nam) {
                System.out.println(sach);
                coKetQua = true;
            }
        }
        if (!coKetQua) {
            System.out.println("Khong co sach nao nhap trong nam: " + nam);
        }
    }

    public void hienThiSachDonGiaCaoNhat() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        double giaMax = dsSach.get(0).getDonGia();
        for (sach_ck sach : dsSach) {
            if (sach.getDonGia() > giaMax) {
                giaMax = sach.getDonGia();
            }
        }
        System.out.println("Cac sach co don gia cao nhat (" + giaMax + "):");
        for (sach_ck sach : dsSach) {
            if (Double.compare(sach.getDonGia(), giaMax) == 0) {
                System.out.println(sach);
            }
        }
    }

    public void locTheoKhoangDonGia(double giaMin, double giaMax) {
        if (giaMin < 0 || giaMax < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am.");
        }
        if (giaMin > giaMax) {
            throw new IllegalArgumentException("Gia toi thieu khong duoc lon hon gia toi da.");
        }
        boolean coKetQua = false;
        for (sach_ck sach : dsSach) {
            double gia = sach.getDonGia();
            if (gia >= giaMin && gia <= giaMax) {
                System.out.println(sach);
                coKetQua = true;
            }
        }
        if (!coKetQua) {
            System.out.println("Khong co sach nao trong khoang don gia [" + giaMin + " .. " + giaMax + "].");
        }
    }

    public void GhiFile(String tenFile) throws IOException {
        String fileDich = (tenFile == null || tenFile.trim().isEmpty()) ? "SACH.TXT" : tenFile;
        try (FileWriter boGhiFile = new FileWriter(fileDich);
             BufferedWriter boDemGhi = new BufferedWriter(boGhiFile)) {
            for (sach_ck sach : dsSach) {
                boDemGhi.write(sach.toFileString());
                boDemGhi.newLine();
            }
            boDemGhi.flush();
        }
    }

    public void DocFile(String tenFile) {
        String fileNguon = (tenFile == null || tenFile.trim().isEmpty()) ? "SACH.TXT" : tenFile;
        ArrayList<sach_ck> danhSachTam = new ArrayList<>();
        FileReader boDocFile = null;
        BufferedReader boDemDoc = null;
        int soDongHopLe = 0;
        int soDongLoi = 0;

        try {
            boDocFile = new FileReader(fileNguon);
            boDemDoc = new BufferedReader(boDocFile);
            String dong;
            int thuTuDong = 0;

            while ((dong = boDemDoc.readLine()) != null) {
                thuTuDong++;
                if (dong.trim().isEmpty()) continue;

                try {
                    String[] mangThongTin = dong.split("\\|");
                    if (mangThongTin.length < 8) {
                        throw new IllegalArgumentException("Thieu cot du lieu.");
                    }

                    String loai = mangThongTin[0].trim();
                    String ma = mangThongTin[1].trim();
                    String ten = mangThongTin[2].trim();
                    String nxb = mangThongTin[3].trim();
                    LocalDate ngay = LocalDate.parse(mangThongTin[4].trim());
                    double gia = Double.parseDouble(mangThongTin[5].trim());
                    int sl = Integer.parseInt(mangThongTin[6].trim());

                    sach_ck.kiemTraDuLieuChung(ma, ten, nxb, ngay, gia, sl);

                    boolean trungMa = false;
                    for (sach_ck daCo : danhSachTam) {
                        if (ma.equalsIgnoreCase(daCo.getMaSach())) {
                            trungMa = true;
                            break;
                        }
                    }
                    if (trungMa) {
                        throw new IllegalArgumentException("Trung ma sach trong file: " + ma);
                    }

                    sach_ck sach;
                    if ("SGK".equalsIgnoreCase(loai) || "1".equals(loai)) {
                        String tt = mangThongTin[7].trim();
                        sach = new sachGK(ma, ten, nxb, ngay, gia, sl, tt);
                    } else if ("STK".equalsIgnoreCase(loai) || "2".equals(loai)) {
                        double thue = Double.parseDouble(mangThongTin[7].trim());
                        if (thue < 0) {
                            throw new IllegalArgumentException("Thue khong duoc am.");
                        }
                        sach = new sachTK(ma, ten, nxb, ngay, gia, sl, thue);
                    } else {
                        throw new IllegalArgumentException("Loai sach khong hop le: " + loai);
                    }

                    danhSachTam.add(sach);
                    soDongHopLe++;
                } catch (Exception loiDong) {
                    soDongLoi++;
                    System.out.println("Dong " + thuTuDong + " khong hop le: " + loiDong.getMessage());
                }
            }

            dsSach = danhSachTam;
            System.out.println("Kiem tra sau doc " + fileNguon
                    + " | Hop le: " + soDongHopLe
                    + " | Loi/Bo qua: " + soDongLoi);
        } catch (Exception loi) {
            System.out.println("Loi doc file: " + loi.getMessage());
        } finally {
            try {
                if (boDemDoc != null) boDemDoc.close();
                if (boDocFile != null) boDocFile.close();
            } catch (IOException loiDong) {
                System.out.println("Loi dong file doc: " + loiDong.getMessage());
            }
        }
    }
}