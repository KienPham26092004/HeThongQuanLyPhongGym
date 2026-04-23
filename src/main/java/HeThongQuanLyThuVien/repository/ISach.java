package HeThongQuanLyThuVien.repository;

import HeThongQuanLyThuVien.model.Sach;

import java.util.List;
import java.util.Optional;

public interface ISach {
    boolean addSach(Sach s);
    boolean deleteSach(String id);
    List<Sach> getAllSach();
    Optional<Sach> SachConHang(String id);
    boolean kTraSach(String id);
    void tangSoLuongSach(String idSach);
    boolean giamSoLuongSach(String idSacn);
}
