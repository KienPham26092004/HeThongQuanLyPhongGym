package HeThongQuanLyDonHang.model;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class DonHang {
    private String maDonHang;
    private String maKhachHang;
    private List<ChiTietDonHang> danhSachChiTiet;
    private LocalDate ngayDat;
    private TrangThaiDonHang trangThai;
    private double tongTien;

    public DonHang(String maDonHang, String maKhachHang, List<ChiTietDonHang> danhSachChiTiet, LocalDate ngayDat, TrangThaiDonHang trangThai) {
        this.maDonHang = maDonHang;
        this.maKhachHang = maKhachHang;
        this.danhSachChiTiet = danhSachChiTiet;
        this.ngayDat = ngayDat;
        this.trangThai = trangThai;
    }

    public double getTongTien() {
        return danhSachChiTiet.stream().mapToDouble(ChiTietDonHang::getThanhTien).sum();
    }
}
