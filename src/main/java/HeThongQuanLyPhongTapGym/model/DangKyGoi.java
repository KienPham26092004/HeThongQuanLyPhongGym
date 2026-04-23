package HeThongQuanLyPhongTapGym.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class DangKyGoi {
    private String maDangKy;
    private String maHoiVien;
    private String maGoi;
    private LocalDate ngayDangKy;
    private LocalDate ngayHetHan;
    TrangThaiDangKyGoi trangThai;
    public boolean conHieuLuc(){
        return !LocalDate.now().isAfter(ngayHetHan);// có nghĩa là ngày hiện tại có nằm sau ngày hạn k nếu mà có trả về true thì có nghĩa là ã hết hạn r, còn nếu chưa trả về false thì chưa hết hạn.
    }
}
