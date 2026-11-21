package quanlythuviensach;

import java.time.LocalDate;

public class SachThamKhao extends Sach {
    private double thue; // So tien thue (VND), khong phai phan tram

    public SachThamKhao(String maSach, LocalDate ngayNhap, double donGia,
                       int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new IllegalArgumentException("Thue khong hop le!");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Loai sach: Sach tham khao");
        super.hienThiThongTin();
        System.out.printf("Thue: %.0f VND%n", thue);
        System.out.printf("Thanh tien: %.0f VND%n", tinhThanhTien());
        System.out.println("------------------------------");
    }
}
