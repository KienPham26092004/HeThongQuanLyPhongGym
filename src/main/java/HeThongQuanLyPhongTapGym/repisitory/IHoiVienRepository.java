package HeThongQuanLyPhongTapGym.repisitory;

import HeThongQuanLyPhongTapGym.model.HoiVien;

import java.util.List;
import java.util.Optional;

public interface IHoiVienRepository {
    boolean addHoiVien(HoiVien hv);
    List<HoiVien> getAllHoiVien();
    boolean deleteHoiVien(String id);
    Optional<HoiVien> findByIDhV(String mahv);
    void updateTienHv(String mahv,double tien);
}
