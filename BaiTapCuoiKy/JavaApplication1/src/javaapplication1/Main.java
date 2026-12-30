package javaapplication1;
import java.util.Scanner;
import java.io.IOException;
public class Main {
    private static final String TEN_FILE = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon = -1;

        do {
            System.out.println("\n=== QUAN LY THU VIEN ===");
            System.out.println("1. Them sach | 2. Hien thi | 3. Sua | 4. Xoa | 5. Tim theo ma");
            System.out.println("6. Tong tien | 7. TB don gia STK | 8. SGK theo NXB");
            System.out.println("9. Ghi file | 10. Doc file | 0. Thoat");
            System.out.print("Chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1:
                        System.out.print("Chon loai (1-SGK, 2-STK): ");
                        int loai = Integer.parseInt(sc.nextLine().trim());
                        Sach s;
                        if (loai == 1) s = new SachGiaoKhoa();
                        else if (loai == 2) s = new SachThamKhao();
                        else throw new IllegalArgumentException("Chi chon 1 hoac 2!");

                        System.out.print("Ma sach: ");
                        s.setMaSach(sc.nextLine());
                        if (ds.kiemTraTrung(s.getMaSach())) {
                            throw new IllegalArgumentException("Ma sach da ton tai!");
                        }
                        s.nhapThongTin(sc);
                        ds.them(s);
                        System.out.println("-> Them thanh cong!");
                        break;
                    case 2:
                        ds.hienThi();
                        break;
                    case 3:
                        System.out.print("Nhap ma can sua: ");
                        Sach cu = ds.timTheoMa(sc.nextLine());
                        Sach moi = (cu instanceof SachGiaoKhoa) ? new SachGiaoKhoa() : new SachThamKhao();
                        moi.setMaSach(cu.getMaSach());
                        moi.nhapThongTin(sc);
                        ds.sua(cu.getMaSach(), moi);
                        System.out.println("-> Sua thanh cong!");
                        break;
                    case 4:
                        System.out.print("Nhap ma can xoa: ");
                        ds.xoa(sc.nextLine());
                        System.out.println("-> Xoa thanh cong!");
                        break;
                    case 5:
                        System.out.print("Nhap ma can tim: ");
                        System.out.println(ds.timTheoMa(sc.nextLine()));
                        break;
                    case 6:
                        System.out.printf("Tong tien SGK: %.2f%n", ds.tongTienSGK());
                        System.out.printf("Tong tien STK: %.2f%n", ds.tongTienSTK());
                        System.out.printf("Tong tat ca: %.2f%n", ds.tongTienTatCa());
                        break;
                    case 7:
                        double tb = ds.tbcDonGiaSTK();
                        if (tb == 0) System.out.println("Chua co STK.");
                        else System.out.printf("TB don gia STK: %.2f%n", tb);
                        break;
                    case 8:
                        System.out.print("Nhap ten NXB: ");
                        ds.xuatSGKTheoNXB(sc.nextLine());
                        break;
                    case 9:
                        ds.ghiFile(TEN_FILE);
                        System.out.println("-> Da ghi file " + TEN_FILE);
                        break;
                    case 10:
                        ds.docFile(TEN_FILE);
                        break;
                    case 0:
                        System.out.println("Thoat.");
                        break;
                    default:
                        System.out.println("Chon tu 0 den 10!");
                }
            } catch (IOException e) {
                System.out.println("Loi file: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
                chon = -1;
            }
        } while (chon != 0);

        sc.close();
    }
}