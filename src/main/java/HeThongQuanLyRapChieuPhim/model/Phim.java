package HeThongQuanLyRapChieuPhim.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Phim {
    private String maPhim;
    private String tenPhim;
    private theLoai theloai;
    private double giaVeCoBan;
}
