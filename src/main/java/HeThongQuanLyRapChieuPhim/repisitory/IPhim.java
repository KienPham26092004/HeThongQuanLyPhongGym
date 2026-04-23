package HeThongQuanLyRapChieuPhim.repisitory;

import HeThongQuanLyRapChieuPhim.model.Phim;

import java.util.List;
import java.util.Optional;

public interface IPhim {
    boolean addPhim(Phim p);
    boolean deletePhim(String id);
    List<Phim> getAllPhim();
    Optional<Phim> findById(String maPhim);
}
