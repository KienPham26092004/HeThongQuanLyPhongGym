package HeThongQuanLyThuVien.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Data
@AllArgsConstructor
public class DocGia {
    private String maDocGia;
    private String hoTen;
    private String soDienThoai;
    private List<String> danhSachDangMuon = new ArrayList<>();
    public DocGia(){

    }
    public void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã độc giả: ");
        maDocGia = sc.nextLine();
        System.out.print("Nhập họ tên: ");
        hoTen = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        soDienThoai = sc.nextLine();
    }
    public void xuat(){
        System.out.println("Mã ộc giả: "+maDocGia);
        System.out.println("Họ tên: "+hoTen);
        System.out.println("Số điện thoại: "+soDienThoai);
        System.out.println("--------- Danh sách sách đang mượn ---------");
        for (String s: danhSachDangMuon){
            System.out.println("Mã sách: "+s);
        }
    }
}
