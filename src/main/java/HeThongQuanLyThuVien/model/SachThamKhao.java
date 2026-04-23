package HeThongQuanLyThuVien.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Scanner;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Data
@AllArgsConstructor
public class SachThamKhao extends Sach{
    private double donGia;
    private double thue;

    @Override
    public double tinhGiaTri() {
        return donGia + thue;
    }

    @Override
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sách: ");
        setMaSach(sc.nextLine());
        System.out.print("Nhập tên sách: ");
        setTenSach(sc.nextLine());
        System.out.print("Nhập tác giả: ");
        setTacGia(sc.nextLine());
        System.out.print("Nhập năm xuất bản: ");
        setNamXuatBan(sc.nextInt());
        sc.nextLine();
        System.out.print("Nhập số lượng tồn: ");
        setSoLuongTon(sc.nextInt());
        sc.nextLine();
        System.out.print("Nhập đơn giá: ");
        donGia = sc.nextDouble();
        sc.nextLine();
        System.out.print("Nhập thuế: ");
        thue = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void xuat() {
        System.out.println("Mã sách: "+getMaSach());
        System.out.println("Tên sách: "+getTenSach());
        System.out.println("Tác giả: "+getTacGia());
        System.out.println("Năm xuất bản: "+getNamXuatBan());
        System.out.println("Số lượng tồn: "+getSoLuongTon());
        System.out.println("Đơn giá: "+donGia);
        System.out.println("Thuế: "+thue);
    }
}
