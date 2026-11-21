package quanlythuviensach;

import java.time.LocalDate;

public class SachGiaoKhoa extends Sach {
    private int tinhTrang; // 1: Moi, 2: Cu

    public SachGiaoKhoa(String maSach, LocalDate ngayNhap, double donGia,
                       int soLuong, String nhaXuatBan, int tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public int getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(int tinhTrang) {
        if (tinhTrang != 1 && tinhTrang != 2) {
            throw new IllegalArgumentException("Tinh trang phai la 1 hoac 2!");
        }
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang == 1) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Loai sach: Sach giao khoa");
        super.hienThiThongTin();
        System.out.println("Tinh trang: " + (tinhTrang == 1 ? "Moi" : "Cu"));
        System.out.printf("Thanh tien: %.0f VND%n", tinhThanhTien());
        System.out.println("------------------------------");
    }
}
