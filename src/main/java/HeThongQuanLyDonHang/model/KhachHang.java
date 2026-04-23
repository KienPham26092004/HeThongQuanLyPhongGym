package HeThongQuanLyDonHang.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
public class KhachHang {
    private String maKhachHang;
    private String hoTen;
    private String soDienThoai;
    private double tongTienDamua = 0;
    private TrangThaiKh trangThai;
}
