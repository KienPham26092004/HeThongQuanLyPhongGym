package HeThongQuanLyPhongTapGym.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class HoiVien {
    private String maHoiVien;
    private String hoTen;
    private String soDienThoai;
    private double tongTienDaDong;
    private TrangThaiHoiVien trangThai;

    public HoiVien(String maHoiVien, String hoTen, String soDienThoai, TrangThaiHoiVien trangThai) {
        this.maHoiVien = maHoiVien;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.trangThai = trangThai;
    }
}
