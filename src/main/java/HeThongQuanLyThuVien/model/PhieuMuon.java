package HeThongQuanLyThuVien.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhieuMuon {
    private String maPhieu;
    private String maDocGia;
    private String maSach;
    private LocalDate ngayMuon;
    private LocalDate hanTra;
    private LocalDate ngayTra;
    private double tienPhat = 0;

    public void nhap(){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Nhập mã phiếu: ");
        maPhieu = sc.nextLine();
        System.out.print("Mã độc giả: ");
        maDocGia = sc.nextLine();
        System.out.print("Mã sách: ");
        maSach = sc.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Nhập ngày mượn (dd/MM/yyyy): ");
        String inputDate = sc.nextLine();
        ngayMuon = LocalDate.parse(inputDate,formatter);

        System.out.println("Nhập hạn trả sách(dd/MM/yyyy): ");
        String inputTra = sc.nextLine();
        hanTra = LocalDate.parse(inputTra,formatter);

    }
    public void xuat(){
        System.out.println("Mã phiếu: "+maPhieu);
        System.out.println("Mã độc giả: "+maDocGia);
        System.out.println("Mã sách: "+maSach);
        System.out.println("Ngày mượn: "+ngayMuon);
        System.out.println("Hạn trả: "+hanTra);
        System.out.println("Ngày trả: "+ngayTra);
        System.out.println("Tiền phạt: "+tienPhat);
    }
}
