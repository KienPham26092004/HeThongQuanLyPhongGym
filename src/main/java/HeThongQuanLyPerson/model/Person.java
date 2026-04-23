package HeThongQuanLyPerson.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Person {
    private String ma;
    private String hoTen;

    public abstract double tinhThuNhap();
    public abstract void nhap();
    public abstract void xuat();
}
