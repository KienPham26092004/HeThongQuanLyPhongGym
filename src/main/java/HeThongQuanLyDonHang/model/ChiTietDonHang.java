package HeThongQuanLyDonHang.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data

public class ChiTietDonHang {
    private String maSanPham;
    private int soLuong;
    private double donGiaTaiThoiDiemHienTaiMua;
    private double thanhTien;

    public ChiTietDonHang(String maSanPham, int soLuong, double donGiaTaiThoiDiemHienTaiMua) {
        this.maSanPham = maSanPham;
        this.soLuong = soLuong;
        this.donGiaTaiThoiDiemHienTaiMua = donGiaTaiThoiDiemHienTaiMua;
    }

    public double getThanhTien() {
        return soLuong * donGiaTaiThoiDiemHienTaiMua;
    }
}
