import java.util.ArrayList;
public class test {
    public static void main (String args) {
        ArrayList <Sach> dsSach = new ArrayList<>();
        Sach Hoa = new Sach();
        Hoa.masach = "001";
        Hoa.tensach = "Hoa Hoc 12";
        Hoa.tacgia = "Nguyen Dat";
        Hoa.namxuatban = 2007;
        Hoa.soluong = 50;
        Sach Toan = new Sach();
        Toan.masach = "002";
        Toan.tenSach = "Toan 12";
        Toan.tacgia = "Nguyen Van Trong Dat";
        Toan.namxuatban = 2007;
        Toan.soluong = 12;

        dsSach.add(Hoa);
        dsSach.add(Toan);

        for (i=1; i<= dsSach.size(); i++) {
            dsSach.get(i).inthongtinsach();
            system.out.println("\n");
        }
    }
}