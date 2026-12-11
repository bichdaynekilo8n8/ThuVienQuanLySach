package quanlythuviensach;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Sach> danhSachSach = new ArrayList<>();
    private static final DateTimeFormatter DINH_DANG_NGAY =
            DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    public static void main(String[] args) {
        // Du lieu mau de demo ca sach giao khoa moi, cu va sach tham khao.
        danhSachSach.add(new SachGiaoKhoa("GK01", LocalDate.of(2026, 11, 10),
                45_000, 10, "NXB Giao Duc", 1));
        danhSachSach.add(new SachGiaoKhoa("GK02", LocalDate.of(2026, 11, 12),
                60_000, 6, "NXB Dai Hoc", 2));
        danhSachSach.add(new SachThamKhao("TK01", LocalDate.of(2026, 11, 15),
                80_000, 4, "NXB Giao Duc", 8_000));
        danhSachSach.add(new SachThamKhao("TK02", LocalDate.of(2026, 11, 18),
                120_000, 3, "NXB Tre", 12_000));

        int luaChon;
        do {
            System.out.println("\n===== QUAN LY THU VIEN SACH =====");
            System.out.println("1. Hien thi danh sach sach");
            System.out.println("2. Them sach moi");
            System.out.println("3. Tim kiem sach theo ma");
            System.out.println("4. Cap nhat thong tin sach");
            System.out.println("5. Xoa sach theo ma");
            System.out.println("6. Tong thanh tien sach trong thu vien");
            System.out.println("7. Trung binh don gia sach tham khao");
            System.out.println("8. Sach giao khoa cua nha xuat ban X");
            System.out.println("0. Thoat");

            luaChon = nhapSoNguyen("Nhap lua chon: ", 0, 8);
            switch (luaChon) {
                case 1:
                    hienThiDanhSach();
                    break;
                case 2:
                    themSach();
                    break;
                case 3:
                    timKiemSach();
                    break;
                case 4:
                    capNhatSach();
                    break;
                case 5:
                    xoaSach();
                    break;
                case 6:
                    tinhTongThanhTien();
                    break;
                case 7:
                    tinhTrungBinhDonGia();
                    break;
                case 8:
                    locSachGiaoKhoaTheoNhaXuatBan();
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh!");
                    break;
                default:
                    break;
            }
        } while (luaChon != 0);
    }

    private static void hienThiDanhSach() {
        if (danhSachSach.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
        }
    }

    private static void themSach() {
        int loai = nhapSoNguyen("Loai sach (1. Giao khoa, 2. Tham khao): ", 1, 2);
        String maSach;
        do {
            maSach = nhapChuoi("Nhap ma sach: ");
            if (timTheoMa(maSach) == null) {
                break;
            }
            System.out.println("Ma sach da ton tai, vui long nhap lai!");
        } while (true);

        LocalDate ngayNhap = nhapNgay("Nhap ngay (dd/MM/yyyy): ");
        double donGia = nhapSoThuc("Nhap don gia: ", 0);
        int soLuong = nhapSoNguyen("Nhap so luong: ", 0, Integer.MAX_VALUE);
        String nhaXuatBan = nhapChuoi("Nhap nha xuat ban: ");

        Sach sachMoi;
        if (loai == 1) {
            int tinhTrang = nhapSoNguyen("Tinh trang (1. Moi, 2. Cu): ", 1, 2);
            sachMoi = new SachGiaoKhoa(maSach, ngayNhap, donGia,
                    soLuong, nhaXuatBan, tinhTrang);
        } else {
            double thue = nhapSoThuc("Nhap so tien thue (VND): ", 0);
            sachMoi = new SachThamKhao(maSach, ngayNhap, donGia,
                    soLuong, nhaXuatBan, thue);
        }

        danhSachSach.add(sachMoi);
        System.out.println("Them sach thanh cong!");
    }

    private static Sach timTheoMa(String maSach) {
        for (Sach sach : danhSachSach) {
            if (sach.getMaSach().equalsIgnoreCase(maSach)) {
                return sach;
            }
        }
        return null;
    }

    private static void timKiemSach() {
        String maSach = nhapChuoi("Nhap ma sach can tim: ");
        Sach sach = timTheoMa(maSach);
        if (sach == null) {
            System.out.println("Khong tim thay sach!");
        } else {
            sach.hienThiThongTin();
        }
    }

    private static void capNhatSach() {
        String maSach = nhapChuoi("Nhap ma sach can sua: ");
        Sach sach = timTheoMa(maSach);
        if (sach == null) {
            System.out.println("Khong tim thay sach!");
            return;
        }

        // Giu nguyen ma sach va loai sach de tranh trung ma.
        LocalDate ngayNhap = nhapNgay("Nhap ngay moi (dd/MM/yyyy): ");
        double donGia = nhapSoThuc("Nhap don gia moi: ", 0);
        int soLuong = nhapSoNguyen("Nhap so luong moi: ", 0, Integer.MAX_VALUE);
        String nhaXuatBan = nhapChuoi("Nhap nha xuat ban moi: ");

        sach.setNgayNhap(ngayNhap);
        sach.setDonGia(donGia);
        sach.setSoLuong(soLuong);
        sach.setNhaXuatBan(nhaXuatBan);

        if (sach instanceof SachGiaoKhoa) {
            int tinhTrang = nhapSoNguyen("Tinh trang moi (1. Moi, 2. Cu): ", 1, 2);
            ((SachGiaoKhoa) sach).setTinhTrang(tinhTrang);
        } else if (sach instanceof SachThamKhao) {
            double thue = nhapSoThuc("Nhap thue moi (VND): ", 0);
            ((SachThamKhao) sach).setThue(thue);
        }
        System.out.println("Cap nhat thanh cong!");
    }

    private static void xoaSach() {
        String maSach = nhapChuoi("Nhap ma sach can xoa: ");
        Sach sach = timTheoMa(maSach);
        if (sach == null) {
            System.out.println("Khong tim thay sach!");
        } else {
            danhSachSach.remove(sach);
            System.out.println("Xoa sach thanh cong!");
        }
    }

    private static void tinhTongThanhTien() {
        double tongThuVien = 0;
        double tongGiaoKhoa = 0;
        double tongThamKhao = 0;
        for (Sach sach : danhSachSach) {
            // Java gọi công thức tính tiền của đúng loại sách.
            double thanhTien = sach.tinhThanhTien();
            tongThuVien += thanhTien;
            if (sach instanceof SachGiaoKhoa) {
                tongGiaoKhoa += thanhTien;
            } else if (sach instanceof SachThamKhao) {
                tongThamKhao += thanhTien;
            }
        }
        System.out.printf("Tong thanh tien sach giao khoa: %.0f VND%n", tongGiaoKhoa);
        System.out.printf("Tong thanh tien sach tham khao: %.0f VND%n", tongThamKhao);
        System.out.printf("Tong thanh tien tat ca sach: %.0f VND%n", tongThuVien);
    }

    private static void tinhTrungBinhDonGia() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach sach : danhSachSach) {
            if (sach instanceof SachThamKhao) {
                tongDonGia += sach.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Chua co sach tham khao!");
        } else {
            System.out.printf("Don gia trung binh sach tham khao: %.2f VND%n",
                    tongDonGia / dem);
        }
    }

    private static void locSachGiaoKhoaTheoNhaXuatBan() {
        String nhaXuatBan = nhapChuoi("Nhap nha xuat ban X: ");
        int dem = 0;
        for (Sach sach : danhSachSach) {
            if (sach instanceof SachGiaoKhoa
                    && sach.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                sach.hienThiThongTin();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Khong co sach giao khoa thuoc nha xuat ban nay!");
        }
    }

    private static String nhapChuoi(String thongBao) {
        while (true) {
            System.out.print(thongBao);
            String giaTri = sc.nextLine().trim();
            if (!giaTri.isEmpty()) {
                return giaTri;
            }
            System.out.println("Khong duoc de trong!");
        }
    }

    private static int nhapSoNguyen(String thongBao, int nhoNhat, int lonNhat) {
        while (true) {
            System.out.print(thongBao);
            try {
                int giaTri = Integer.parseInt(sc.nextLine().trim());
                if (giaTri >= nhoNhat && giaTri <= lonNhat) {
                    return giaTri;
                }
            } catch (NumberFormatException e) {
                // Thu nhap lai.
            }
            System.out.println("Vui long nhap so nguyen hop le!");
        }
    }

    private static double nhapSoThuc(String thongBao, double nhoNhat) {
        while (true) {
            System.out.print(thongBao);
            try {
                double giaTri = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(giaTri) && giaTri >= nhoNhat) {
                    return giaTri;
                }
            } catch (NumberFormatException e) {
                // Thu nhap lai.
            }
            System.out.println("Vui long nhap so hop le (dung dau cham cho phan thap phan)!");
        }
    }

    private static LocalDate nhapNgay(String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return LocalDate.parse(sc.nextLine().trim(), DINH_DANG_NGAY);
            } catch (DateTimeParseException e) {
                System.out.println("Ngay khong hop le, vi du: 21/11/2026!");
            }
        }
    }
}
