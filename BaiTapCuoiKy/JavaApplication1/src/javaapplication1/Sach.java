package javaapplication1;
import java.time.Year;
import java.util.Scanner;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach() {}

    public Sach(String maSach, String tieuDe, int namXuatBan,
                double donGia, int soLuong, String nhaXuatBan) {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    private String kiemTraChuoi(String s, String ten) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException(ten + " khong duoc de trong!");
        }
        if (s.contains(";")) {
            throw new IllegalArgumentException(ten + " khong duoc chua dau ';'!");
        }
        return s.trim();
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = kiemTraChuoi(maSach, "Ma sach"); }

    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = kiemTraChuoi(tieuDe, "Tieu de"); }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        int namNay = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namNay) {
            throw new IllegalArgumentException("Nam XB phai tu 1 den " + namNay + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (!Double.isFinite(donGia) || donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai la so hop le lon hon 0!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am!");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "NXB"); }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Tieu de: ");
        setTieuDe(sc.nextLine());
        System.out.print("Nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("So luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
    }

    protected String phanChungFile() {
        return maSach + ";" + tieuDe + ";" + namXuatBan + ";"
                + donGia + ";" + soLuong + ";" + nhaXuatBan;
    }

    public abstract String toFileString();

    @Override
    public String toString() {
        return "Ma: " + maSach + " | Tieu de: " + tieuDe + " | Nam: " + namXuatBan
                + " | Gia: " + String.format("%.2f", donGia)
                + " | SL: " + soLuong + " | NXB: " + nhaXuatBan;
    }
}