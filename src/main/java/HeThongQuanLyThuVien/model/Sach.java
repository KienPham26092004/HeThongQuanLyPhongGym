package HeThongQuanLyThuVien.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Sach {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private int namXuatBan;
    private int soLuongTon;

    public abstract double tinhGiaTri();
    public abstract void nhap();
    public abstract void xuat();
}
