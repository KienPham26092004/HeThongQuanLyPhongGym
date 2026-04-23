package HeThongQuanLyDonHang.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SanPham {
    private String maSanPham;
    private String tenSanPham;
    private double gia;
    private int soLuongTon;
    private TrangThaiSanPham trangThai;
}
