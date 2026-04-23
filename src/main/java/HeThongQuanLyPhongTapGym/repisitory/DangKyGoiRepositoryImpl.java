package HeThongQuanLyPhongTapGym.repisitory;

import HeThongQuanLyPhongTapGym.model.DangKyGoi;
import HeThongQuanLyPhongTapGym.model.TrangThaiDangKyGoi;

import java.util.*;

public class DangKyGoiRepositoryImpl implements IDangKyGoiRepository{
    private final Map<String, DangKyGoi> mapDangKyGoi;

    public DangKyGoiRepositoryImpl(){
        this.mapDangKyGoi = new HashMap<>();
    }
    @Override
    public boolean addDangKyGoi(DangKyGoi dk) {
        if (mapDangKyGoi.containsKey(dk.getMaDangKy())){
            return false;
        }
        mapDangKyGoi.put(dk.getMaDangKy(),dk);
        return true;
    }

    @Override
    public boolean deleteDangKyGoi(String id) {
        if (!mapDangKyGoi.containsKey(id)){
            return false;
        }
        mapDangKyGoi.remove(id);
        return true;
    }

    @Override
    public List<DangKyGoi> getAllDangKyGoi() {
        return new ArrayList<>(mapDangKyGoi.values());
    }

    @Override
    public Optional<DangKyGoi> findById(String maDKG) {
        return Optional.ofNullable(mapDangKyGoi.get(maDKG));
    }

    @Override
    public void updateTrangThai(String madkg, TrangThaiDangKyGoi tt) {
        mapDangKyGoi.get(madkg).setTrangThai(tt);
    }
}
