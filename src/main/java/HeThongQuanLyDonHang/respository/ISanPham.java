package HeThongQuanLyDonHang.respository;

import HeThongQuanLyDonHang.model.SanPham;

import java.util.List;
import java.util.Optional;

public interface ISanPham {
    boolean addSanPham(SanPham sp);
    boolean deleteSanPham(String id);
    List<SanPham> getAllSanPham();
    void updateSoLuong(String id, int soLuongMoi);
    Optional<SanPham> findByid(String masp);
    double layDonGiaSP(String idsp);
}
