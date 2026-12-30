package javaapplication1;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    private int timViTri(String ma) {
        if (ma == null) {
            return -1;
        }
        String maTim = ma.trim();
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equalsIgnoreCase(maTim)) {
                return i;
            }
        }
        return -1;
    }

    public boolean kiemTraTrung(String ma) {
        return timViTri(ma) != -1;
    }

    public void them(Sach s) {
        if (s == null || kiemTraTrung(s.getMaSach())) {
            throw new IllegalArgumentException("Sach bi null hoac trung ma!");
        }
        ds.add(s);
    }

    public Sach timTheoMa(String ma) throws Exception {
        int i = timViTri(ma);
        if (i == -1) {
            throw new Exception("Khong tim thay sach co ma: " + ma);
        }
        return ds.get(i);
    }

    public void sua(String ma, Sach sMoi) throws Exception {
        int i = timViTri(ma);
        if (i == -1) {
            throw new Exception("Khong tim thay sach can sua: " + ma);
        }
        if (sMoi == null) {
            throw new IllegalArgumentException("Sach moi khong duoc null!");
        }
        if (!sMoi.getMaSach().equalsIgnoreCase(ma.trim()) && kiemTraTrung(sMoi.getMaSach())) {
            throw new IllegalArgumentException("Ma sach moi bi trung: " + sMoi.getMaSach());
        }
        ds.set(i, sMoi);
    }

    public void xoa(String ma) throws Exception {
        int i = timViTri(ma);
        if (i == -1) {
            throw new Exception("Khong tim thay sach can xoa: " + ma);
        }
        ds.remove(i);
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    public double tongTienSGK() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tongTienSTK() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tongTienTatCa() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tbcDonGiaSTK() {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        return dem > 0 ? tong / dem : 0;
    }

    public void xuatSGKTheoNXB(String nxb) {
        if (nxb == null || nxb.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten NXB khong duoc de trong!");
        }
        boolean thay = false;
        String tenNXB = nxb.trim();
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(tenNXB)) {
                System.out.println(s);
                thay = true;
            }
        }
        if (!thay) System.out.println("Khong co SGK cua NXB: " + tenNXB);
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : ds) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        ArrayList<Sach> tam = new ArrayList<>();
        int soDong = 0, soLoi = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String dong;
            while ((dong = br.readLine()) != null) {
                soDong++;
                if (soDong == 1 && dong.startsWith("\uFEFF")) {
                    dong = dong.substring(1);
                }
                if (dong.trim().isEmpty()) continue;

                try {
                    String[] p = dong.split(";", -1);
                    if (p.length != 8) {
                        throw new IllegalArgumentException("Phai du 8 cot");
                    }
                    String loai = p[0].trim();
                    String ma = p[1].trim();
                    String tieuDe = p[2].trim();
                    int namXB = Integer.parseInt(p[3].trim());
                    double donGia = Double.parseDouble(p[4].trim());
                    int soLuong = Integer.parseInt(p[5].trim());
                    String nxb = p[6].trim();

                    for (Sach s : tam) {
                        if (s.getMaSach().equalsIgnoreCase(ma)) {
                            throw new IllegalArgumentException("Trung ma: " + ma);
                        }
                    }

                    if (loai.equalsIgnoreCase("SGK")) {
                        tam.add(new SachGiaoKhoa(ma, tieuDe, namXB, donGia, soLuong, nxb, p[7].trim()));
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(p[7].trim());
                        tam.add(new SachThamKhao(ma, tieuDe, namXB, donGia, soLuong, nxb, thue));
                    } else {
                        throw new IllegalArgumentException("Sai loai sach: " + loai);
                    }
                } catch (Exception e) {
                    soLoi++;
                    System.out.println("Bo qua dong " + soDong + ": " + e.getMessage());
                }
            }
        }

        if (tam.isEmpty() && soLoi > 0) {
            System.out.println("Khong co dong hop le nao (co " + soLoi + " dong loi). Giu nguyen danh sach cu.");
            return;
        }
        ds = tam;
        System.out.println("Doc xong: " + tam.size() + " sach hop le, " + soLoi + " dong loi.");
    }
}