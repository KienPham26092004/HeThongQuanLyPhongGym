package HeThongQuanLyRapChieuPhim.repisitory;

import HeThongQuanLyRapChieuPhim.model.Phim;

import java.util.*;

public class PhimRepositoryIpml implements IPhim{
    private Map<String,Phim> mapPhim;
    public PhimRepositoryIpml(){
        this.mapPhim = new HashMap<>();
    }
    @Override
    public boolean addPhim(Phim p) {
        if (mapPhim.containsKey(p.getMaPhim())){
            return false;
        }
        mapPhim.put(p.getMaPhim(),p);
        return true;
    }

    @Override
    public boolean deletePhim(String id) {
        if (mapPhim.containsKey(id)){
            mapPhim.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Phim> getAllPhim() {
        return new ArrayList<>(mapPhim.values());
    }

    @Override
    public Optional<Phim> findById(String maPhim) {
        return Optional.ofNullable(mapPhim.get(maPhim));
    }
}
