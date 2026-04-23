package QuanLyNguoiTrongTruongHoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Scanner;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SinhVien implements Person {
    private String id;
    private String hoTen;
    private double diemTB;
    private double hocPhi;

    @Override
    public double tinhThuNhap(){
        return -hocPhi;
    }

    @Override
    public String getMa() {
        return id;
    }

    @Override
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sinh viên: ");
        id = sc.nextLine();
        System.out.print("Nhập họ tên sinh viên: ");
        hoTen = sc.nextLine();
        System.out.print("Nhập điểm trung bình: ");
        diemTB = sc.nextDouble();
        sc.nextLine();
        System.out.print("Nhập học phí: ");
        hocPhi = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void xuat() {
        System.out.println("Mã sinh viên: "+id);
        System.out.println("Họ tên: "+hoTen);
        System.out.println("Điểm trung bình: "+String.format("%,.2f",diemTB));
        System.out.println("Học phí: "+String.format("%,.0f",hocPhi));
        System.out.println("Thu nhập: "+ String.format("%,.0f",tinhThuNhap()));
    }
}
