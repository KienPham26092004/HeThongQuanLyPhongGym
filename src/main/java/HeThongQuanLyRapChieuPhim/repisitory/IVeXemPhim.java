package HeThongQuanLyRapChieuPhim.repisitory;

import HeThongQuanLyRapChieuPhim.model.VeXemPhim;

import java.util.List;
import java.util.Optional;

public interface IVeXemPhim {
    boolean addVeXemPhim(VeXemPhim vxp);
    boolean deleteVeXemPhim(String id);
    Optional<VeXemPhim> findByIdVXP(String maVeXemPhim);
    List<VeXemPhim> getAllVeXemPhim();
}
