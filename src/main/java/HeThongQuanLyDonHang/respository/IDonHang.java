package HeThongQuanLyDonHang.respository;

import HeThongQuanLyDonHang.model.DonHang;
import HeThongQuanLyDonHang.model.TrangThaiDonHang;

import java.util.List;
import java.util.Optional;

public interface IDonHang {
    boolean addDonHang(DonHang dh);
    List<DonHang> getAllDonHang();
    void updateTTDonHang(String id, TrangThaiDonHang tt);
    Optional<DonHang> layDHTheoMa(String madh);
}
