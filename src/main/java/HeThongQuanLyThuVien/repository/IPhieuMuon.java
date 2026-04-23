package HeThongQuanLyThuVien.repository;

import HeThongQuanLyThuVien.model.PhieuMuon;

import java.time.LocalDate;
import java.util.List;

public interface IPhieuMuon {
    boolean addPhieuMuon(PhieuMuon p);
    boolean traSach(String idPhieuMuon, LocalDate dateTraSach);
    List<PhieuMuon> getAllPhieuMuon();
}
