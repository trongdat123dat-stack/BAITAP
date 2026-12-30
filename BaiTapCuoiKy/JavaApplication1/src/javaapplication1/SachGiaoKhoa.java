
package javaapplication1;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {}

    public SachGiaoKhoa(String maSach, String tieuDe, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, tieuDe, namXuatBan, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null) {
            throw new IllegalArgumentException("Tinh trang khong duoc de trong!");
        }
        String tt = tinhTrang.trim().toLowerCase();
        if (tt.equals("moi") || tt.equals("mới")) {
            this.tinhTrang = "moi";
        } else if (tt.equals("cu") || tt.equals("cũ")) {
            this.tinhTrang = "cu";
        } else {
            throw new IllegalArgumentException("Tinh trang chi nhan 'moi' hoac 'cu'!");
        }
    }

    @Override
    public double tinhThanhTien() {
        return "moi".equals(tinhTrang)
                ? getSoLuong() * getDonGia()
                : getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("Tinh trang (moi/cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public String toFileString() {
        return "SGK;" + phanChungFile() + ";" + tinhTrang;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + " | Tinh trang: " + tinhTrang
                + " | Thanh tien: " + String.format("%.2f", tinhThanhTien());
    }
}