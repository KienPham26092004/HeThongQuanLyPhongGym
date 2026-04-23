package HeThongQuanLyRapChieuPhim.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class VeXemPhim {
    private String maVe;
    private String maPhim;
    private String tenKhachHang;
    private LocalDate ngayChieu;
    private int soLuongGhe;
    private double tongTien;
}
