package quanlythuviensach;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Sach implements IThanhtien {
    private String maSach;
    private LocalDate ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach(String maSach, LocalDate ngayNhap, double donGia,
                int soLuong, String nhaXuatBan) {
        setMaSach(maSach);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public LocalDate getNgayNhap() {
        return ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc rong!");
        }
        this.maSach = maSach.trim();
    }

    public void setNgayNhap(LocalDate ngayNhap) {
        if (ngayNhap == null) {
            throw new IllegalArgumentException("Ngay nhap khong hop le!");
        }
        this.ngayNhap = ngayNhap;
    }

    public void setDonGia(double donGia) {
        if (!Double.isFinite(donGia) || donGia < 0) {
            throw new IllegalArgumentException("Don gia khong hop le!");
        }
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am!");
        }
        this.soLuong = soLuong;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc rong!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    @Override
    public abstract double tinhThanhTien();

    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ngay nhap: " + ngayNhap.format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.printf("Don gia: %.0f VND%n", donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }
}
