package HeThongQuanLyRapChieuPhim.repisitory;

import HeThongQuanLyRapChieuPhim.model.VeXemPhim;

import java.util.*;

public class VeXemPhimPositoryipml implements IVeXemPhim{
    private Map<String,VeXemPhim> mapVeXemPhim;
    public VeXemPhimPositoryipml(){
        this.mapVeXemPhim = new HashMap<>();
    }
    @Override
    public boolean addVeXemPhim(VeXemPhim vxp) {
        if (mapVeXemPhim.containsKey(vxp.getMaPhim())){
            return false;
        }
        mapVeXemPhim.put(vxp.getMaPhim(), vxp);
        return true;
    }

    @Override
    public boolean deleteVeXemPhim(String id) {
        if (mapVeXemPhim.containsKey(id)){
            mapVeXemPhim.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public Optional<VeXemPhim> findByIdVXP(String maVeXemPhim) {
        return Optional.ofNullable(mapVeXemPhim.get(maVeXemPhim));
    }

    @Override
    public List<VeXemPhim> getAllVeXemPhim() {
        return new ArrayList<>(mapVeXemPhim.values());
    }
}
