package QuanLyNguoiTrongTruongHoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Scanner;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiangVien implements Person {
    private String id;
    private String hoTen;
    private double luongCoBan;
    private int soTietDay;

    @Override
    public double tinhThuNhap(){
        return luongCoBan + soTietDay * 100000;
    }

    @Override
    public String getMa() {
        return id;
    }

    @Override
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã giảng viên: ");
        id = sc.nextLine();
        System.out.print("Nhập họ tên giảng viên: ");
        hoTen = sc.nextLine();
        System.out.print("Nhập lương cơ bản: ");
        luongCoBan = sc.nextDouble();
        sc.nextLine();
        System.out.print("Nhập số tiết dạy: ");
        soTietDay = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void xuat() {
        System.out.println("Mã giảng viên: "+id);
        System.out.println("Họ tên: "+hoTen);
        System.out.println("Lương cơ bản: "+String.format("%,.0f",luongCoBan));
        System.out.println("Số tiết dạy: "+soTietDay);
        System.out.println("Tổng thu nhập: "+String.format("%,.0f",tinhThuNhap()));
    }
}
