import java.util.ArrayList;
import java.util.Scanner;

class Sach {
    protected String maSach;
    protected String ngayNhap; // Định dạng dd/mm/yyyy
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {}

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhập mã sách: ");
        maSach = sc.nextLine();
        System.out.print("Nhập ngày nhập (ngày/tháng/năm): ");
        ngayNhap = sc.nextLine();
        System.out.print("Nhập đơn giá: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập số lượng: ");
        soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập nhà xuất bản: ");
        nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.printf("Mã: %s | Ngày nhập: %s | Đơn giá: %.2f | SL: %d | NXB: %s",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }

    public double tinhThanhTien() {
        return soLuong * donGia;
    }
}

class SachGiaoKhoa extends Sach {
    private String tinhTrang; 

    public SachGiaoKhoa() {}

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhập tình trạng (moi / cu): ");
        tinhTrang = sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi") || tinhTrang.equalsIgnoreCase("mới")) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Tình trạng: %s | Thành tiền: %.2f\n", tinhTrang, tinhThanhTien());
    }
}

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {}

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhập tiền thuế: ");
        thue = Double.parseDouble(sc.nextLine());
    }
    
    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Thuế: %.2f | Thành tiền: %.2f\n", thue, tinhThanhTien());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSach = new ArrayList<>();

        System.out.print("Nhập tổng số lượng sách muốn quản lý: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin sách thứ " + (i + 1) + " ---");
            System.out.print("Chọn loại sách (1 - Sách giáo khoa, 2 - Sách tham khảo): ");
            int loai = Integer.parseInt(sc.nextLine());

            Sach s;
            if (loai == 1) {
                s = new SachGiaoKhoa();
            } else {
                s = new SachThamKhao();
            }
            s.nhap(sc);
            danhSach.add(s);
        }

        System.out.println("\n--- DANH SÁCH CÁC LOẠI SÁCH ---");
        for (Sach s : danhSach) {
            s.xuat();
        }

        double tongTienSGK = 0;
        double tongTienSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongTienSTK += s.tinhThanhTien();
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }

        System.out.printf("\nTổng thành tiền Sách giáo khoa: %.2f\n", tongTienSGK);
        System.out.printf("Tổng thành tiền Sách tham khảo: %.2f\n", tongTienSTK);

        double tbcDonGiaSTK = (demSTK > 0) ? (tongDonGiaSTK / demSTK) : 0;
        System.out.printf("Trung bình cộng đơn giá Sách tham khảo: %.2f\n", tbcDonGiaSTK);

        System.out.print("\nNhập tên nhà xuất bản X cần tìm sách giáo khoa: ");
        String nxbCanTim = sc.nextLine();

        System.out.println("=== SÁCH GIÁO KHOA CỦA NXB " + nxbCanTim.toUpperCase() + " ===");
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbCanTim)) {
                s.xuat();
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Không có sách giáo khoa nào thuộc nhà xuất bản này.");
        }

        sc.close();
    }
}