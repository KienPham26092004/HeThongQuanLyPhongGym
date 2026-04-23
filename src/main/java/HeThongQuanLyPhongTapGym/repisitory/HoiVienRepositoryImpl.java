package HeThongQuanLyPhongTapGym.repisitory;

import HeThongQuanLyPhongTapGym.model.HoiVien;

import java.util.*;

public class HoiVienRepositoryImpl implements IHoiVienRepository{
    private final Map<String,HoiVien> mapHV;

    public HoiVienRepositoryImpl(){
        this.mapHV = new HashMap<>();
    }
    @Override
    public boolean addHoiVien(HoiVien hv) {
        if (mapHV.containsKey(hv.getMaHoiVien())){
            return false;
        }
        mapHV.put(hv.getMaHoiVien(),hv);
        return true;
    }

    @Override
    public List<HoiVien> getAllHoiVien() {
        return new ArrayList<>(mapHV.values());
    }

    @Override
    public boolean deleteHoiVien(String id) {
        if (!mapHV.containsKey(id)){
            return false;
        }
        mapHV.remove(id);
        return true;
    }

    @Override
    public Optional<HoiVien> findByIDhV(String mahv) {
        return Optional.ofNullable(mapHV.get(mahv));
    }

    @Override
    public void updateTienHv(String mahv, double tien) {
        mapHV.get(mahv).setTongTienDaDong(tien);
    }
}
