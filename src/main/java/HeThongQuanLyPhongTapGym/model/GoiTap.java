package HeThongQuanLyPhongTapGym.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class GoiTap {
    private String maGoi;
    private String tenGoi;
    private double gia;
    private int thoihanThang;
    TrangThaiGoiTap trangThai;
}
