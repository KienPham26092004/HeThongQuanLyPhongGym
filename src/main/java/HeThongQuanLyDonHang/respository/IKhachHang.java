package HeThongQuanLyDonHang.respository;

import HeThongQuanLyDonHang.model.KhachHang;

import java.util.List;
import java.util.Optional;

public interface IKhachHang {
    boolean addKhachHang(KhachHang kh);
    boolean deleteKhachHang(String id);
    List<KhachHang> getAllKhachHang();
    boolean kiemTraKhachHang(String id);
    void capNhatTongTienDaMuaCuaKhach(String makh, double tongTien);
    Optional<KhachHang> findbyIDKH(String makh);
}
