import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int luaChon;

        // Bài 3: Danh sách lưu từng cuốn sách dưới dạng chuỗi
        ArrayList<String> danhSachSach = new ArrayList<>();

        do {
            System.out.println("\n========= MENU QUAN LY THU VIEN =========");
            System.out.println("1. Them sach");
            System.out.println("2. Hien thi sach");
            System.out.println("3. Tim sach theo ma");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Sua sach theo ma");
            System.out.println("6. Tinh tong so luong");
            System.out.println("7. Tinh tong gia tri");
            System.out.println("8. Thoat");
            System.out.print("Moi ban chon: ");

            luaChon = sc.nextInt();
            sc.nextLine(); // Dọn rác bộ đệm Enter

            switch (luaChon) {
                case 1:
                    // Giữ nguyên vòng lặp nhập n sách cũ của cậu
                    System.out.print("Nhap so luong sach can them n = ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 1; i <= n; i++) {
                        System.out.println("\n--- Nhap cuon sach thu " + i + " ---");
                        System.out.print("Nhap Ma Sach: ");
                        String maSach = sc.nextLine();

                        System.out.print("Nhap Ten Sach: ");
                        String tenSach = sc.nextLine();

                        System.out.print("Nhap Tac Gia: ");
                        String tacGia = sc.nextLine();

                        System.out.println("Chon Loai Sach (1. Giao khoa, 2. Tham khao, 3. Chuyen nganh, 4. Khac): ");
                        int loaiSach = sc.nextInt();

                        System.out.print("Nhap nam xuat ban: ");
                        int namXuatBan = sc.nextInt();

                        System.out.print("Nhap Don Gia: ");
                        double donGia = sc.nextDouble();

                        System.out.print("Nhap So Luong: ");
                        int soLuong = sc.nextInt();
                        sc.nextLine();

                        // Nối thành một chuỗi duy nhất để nhét vào danh sách
                        String thongTin = maSach + "," + tenSach + "," + tacGia + "," + loaiSach + "," + namXuatBan + "," + donGia + "," + soLuong;
                        danhSachSach.add(thongTin);
                    }
                    System.out.println("-> Da them xong " + n + " cuon sach vao he thong.");
                    break;

                case 2:
                    // Hiển thị toàn bộ sách
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Danh sach hien dang trong!");
                    } else {
                        System.out.println("\n--- DANH SACH SACH TRONG KHO ---");
                        for (String s : danhSachSach) {
                            String[] p = s.split(",");
                            System.out.println("Ma: " + p[0] + " | Ten: " + p[1] + " | TG: " + p[2]
                                    + " | Loai: " + p[3] + " | Nam: " + p[4]
                                    + " | Don Gia: " + p[5] + " | So Luong: " + p[6]);
                        }
                    }
                    break;

                case 3:
                    // Tìm sách theo mã (Nâng cấp từ code cũ: duyệt ArrayList thay vì chỉ xem cuốn cuối)
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Chua co cuon sach nao trong he thong de tim!");
                        break;
                    }

                    System.out.print("Nhap ma sach can tim: ");
                    String maTim = sc.nextLine();
                    boolean timThay = false;

                    for (String s : danhSachSach) {
                        String[] p = s.split(",");
                        if (p[0].equalsIgnoreCase(maTim)) {
                            System.out.println("-> Da tim thay cuon sach:");
                            System.out.println("Ma: " + p[0] + " | Ten: " + p[1] + " | TG: " + p[2]
                                    + " | Loai: " + p[3] + " | Nam: " + p[4]
                                    + " | Don Gia: " + p[5] + " | So Luong: " + p[6]);
                            timThay = true;
                            break;
                        }
                    }

                    if (!timThay) {
                        System.out.println("Khong tim thay sach co ma: " + maTim);
                    }
                    break;

                case 4:
                    // Xóa sách theo mã
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Danh sach trong, khong co gi de xoa!");
                        break;
                    }

                    System.out.print("Nhap ma sach can xoa: ");
                    String maXoa = sc.nextLine();
                    boolean daXoa = false;

                    for (int i = 0; i < danhSachSach.size(); i++) {
                        String[] p = danhSachSach.get(i).split(",");
                        if (p[0].equalsIgnoreCase(maXoa)) {
                            danhSachSach.remove(i);
                            daXoa = true;
                            System.out.println("-> Da xoa thanh cong sach co ma: " + maXoa);
                            break;
                        }
                    }

                    if (!daXoa) {
                        System.out.println("Khong tim thay ma sach can xoa!");
                    }
                    break;

                case 5:
                    // Sửa sách theo mã
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Danh sach trong!");
                        break;
                    }

                    System.out.print("Nhap ma sach can sua: ");
                    String maSua = sc.nextLine();
                    int viTriSua = -1;

                    for (int i = 0; i < danhSachSach.size(); i++) {
                        String[] p = danhSachSach.get(i).split(",");
                        if (p[0].equalsIgnoreCase(maSua)) {
                            viTriSua = i;
                            break;
                        }
                    }

                    if (viTriSua != -1) {
                        System.out.println("-> Tim thay sach! Nhap lai thong tin moi:");
                        System.out.print("Nhap Ten Sach moi: ");
                        String tenMoi = sc.nextLine();

                        System.out.print("Nhap Tac Gia moi: ");
                        String tgMoi = sc.nextLine();

                        System.out.println("Chon Loai Sach moi: ");
                        int loaiMoi = sc.nextInt();

                        System.out.print("Nhap nam xuat ban moi: ");
                        int namMoi = sc.nextInt();

                        System.out.print("Nhap Don Gia moi: ");
                        double giaMoi = sc.nextDouble();

                        System.out.print("Nhap So Luong moi: ");
                        int slMoi = sc.nextInt();
                        sc.nextLine();

                        String sachMoi = maSua + "," + tenMoi + "," + tgMoi + "," + loaiMoi + "," + namMoi + "," + giaMoi + "," + slMoi;
                        danhSachSach.set(viTriSua, sachMoi);
                        System.out.println("-> Cap nhat thong tin sach thanh cong!");
                    } else {
                        System.out.println("Khong tim thay ma sach can sua!");
                    }
                    break;

                case 6:
                    // Tính tổng số lượng
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Chua co du lieu sach!");
                    } else {
                        int tongSL = 0;
                        for (String s : danhSachSach) {
                            String[] p = s.split(",");
                            tongSL += Integer.parseInt(p[6]); // p[6] là số lượng
                        }
                        System.out.println("\n-> Tong so luong sach trong kho: " + tongSL);
                    }
                    break;

                case 7:
                    // Tính tổng giá trị
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Chua co du lieu sach!");
                    } else {
                        double tongGia = 0;
                        for (String s : danhSachSach) {
                            String[] p = s.split(",");
                            double gia = Double.parseDouble(p[5]); // p[5] là đơn giá
                            int sl = Integer.parseInt(p[6]);       // p[6] là số lượng
                            tongGia += (gia * sl);
                        }
                        System.out.println("\n-> Tong gia tri kho sach: " + tongGia);
                    }
                    break;

                case 8:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Chon sai, vui long chon lai tu 1 den 8!");
            }
        } while (luaChon != 8);
    }
}