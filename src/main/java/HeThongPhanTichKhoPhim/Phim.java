package HeThongPhanTichKhoPhim;
import lombok.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.Scanner;

@Data// Tự sinh Getter, Setter, toString, equals, hashCode
@NoArgsConstructor// Tự sinh Constructor không tham số
@AllArgsConstructor// Tự sinh Constructor đầy đủ tham số
public class Phim implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String tenPhim;
    private String daoDien;
    private int namSX;
    private double rating;
    private String theLoai;

    public void nhap(Scanner sc){
        System.out.print("Nhập tên phim: ");
        tenPhim = sc.nextLine();
        System.out.print("Nhập đạo điễn: ");
        daoDien = sc.nextLine();
        System.out.print("Nhập năm sản xuất: ");
        namSX = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhập đánh giá: ");
        rating = sc.nextDouble();
        sc.nextLine();
        System.out.print("Nhập the loại: ");
        theLoai = sc.nextLine();
    }
    public void xuat(){
        System.out.println("Tên phim: "+tenPhim);
        System.out.println("Đạo diễn: "+daoDien);
        System.out.println("Năm sản xuất: "+namSX);
        System.out.println("Đánh giá: "+rating);
        System.out.println("Thể loại: "+theLoai);
    }
}
