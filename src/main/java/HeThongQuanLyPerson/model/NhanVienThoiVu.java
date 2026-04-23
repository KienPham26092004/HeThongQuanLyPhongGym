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
public class NhanVienThoiVu extends Person{
    private double luongTheoGio;
    private int soGioLam;

    @Override
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã nhân viên: ");
        setMa(sc.nextLine());
        System.out.print("Nhập họ tên: ");
        setHoTen(sc.nextLine());
        System.out.print("Nhập lương theo giờ: ");
        luongTheoGio = sc.nextDouble();
        sc.nextLine();
        System.out.print("Nhập số giờ làm: ");
        soGioLam = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void xuat() {
        System.out.println("Mã nhân viên: "+getMa());
        System.out.println("Họ tên: "+getHoTen());
        System.out.println("Lương theo giờ: "+String.format("%,.0f",luongTheoGio)+" VNĐ");
        System.out.println("Số giờ làm: "+soGioLam);
    }


    @Override
    public double tinhThuNhap() {
        return luongTheoGio * soGioLam;
    }
}
