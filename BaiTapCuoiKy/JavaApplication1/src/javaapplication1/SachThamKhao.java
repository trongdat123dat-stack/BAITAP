package javaapplication1;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {}

    public SachThamKhao(String maSach, String tieuDe, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, tieuDe, namXuatBan, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() { return thue; }
    public void setThue(double thue) {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new IllegalArgumentException("Thue phai la so hop le khong am!");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("Thue: ");
        setThue(Double.parseDouble(sc.nextLine().trim()));
    }

    @Override
    public String toFileString() {
        return "STK;" + phanChungFile() + ";" + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString()
                + " | Thue: " + String.format("%.2f", thue)
                + " | Thanh tien: " + String.format("%.2f", tinhThanhTien());
    }
}