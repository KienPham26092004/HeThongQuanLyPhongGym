package HeThongQuanLyPerson.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Scanner;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NhanVienChinhThuc extends Person{
    private double luongCoBan;
    private double phuCap;
    @Override
    public double tinhThuNhap() {
        return luongCoBan + phuCap;
    }

    @Override
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã nhân viên: ");
        setMa(sc.nextLine());
        System.out.print("Nhập họ tên nhân viên: ");
        setHoTen(sc.nextLine());
        System.out.print("Nhập lương cơ bản: ");
        luongCoBan = sc.nextDouble();
        sc.nextLine();
        System.out.print("Nhập phụ cấp: ");
        phuCap = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void xuat() {
        System.out.println("Mã nhân viên: "+getMa());
        System.out.println("Họ tên: "+getHoTen());
        System.out.println("Lương cơ bản: "+String.format("%,.0f",luongCoBan)+" VNĐ");
        System.out.println("Phụ cấp: "+String.format("%,.0f",phuCap)+" VNĐ");
    }

}
