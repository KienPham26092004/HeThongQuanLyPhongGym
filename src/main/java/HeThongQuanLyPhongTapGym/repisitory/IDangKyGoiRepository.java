package HeThongQuanLyPhongTapGym.repisitory;

import HeThongQuanLyPhongTapGym.model.DangKyGoi;
import HeThongQuanLyPhongTapGym.model.TrangThaiDangKyGoi;

import java.util.List;
import java.util.Optional;

public interface IDangKyGoiRepository {
    boolean addDangKyGoi(DangKyGoi dk);
    boolean deleteDangKyGoi(String id);
    List<DangKyGoi> getAllDangKyGoi();
    Optional<DangKyGoi> findById(String maDKG);
    void updateTrangThai(String madkg , TrangThaiDangKyGoi tt);
}
