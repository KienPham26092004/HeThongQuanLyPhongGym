package HeThongQuanLyPhongTapGym.repisitory;

import HeThongQuanLyPhongTapGym.model.GoiTap;

import java.util.*;

public class GoiTapRepositoryImpl implements IGoiTapRepository{
    private final Map<String, GoiTap> mapGoiTap;

    public GoiTapRepositoryImpl(){
        this.mapGoiTap = new HashMap<>();
    }
    @Override
    public boolean addGoiTap(GoiTap gt) {
        if (mapGoiTap.containsKey(gt.getMaGoi())){
            return false;
        }
        mapGoiTap.put(gt.getMaGoi(),gt);
        return true;
    }

    @Override
    public boolean deleteGoiTap(String id) {
        if (!mapGoiTap.containsKey(id)){
            return false;
        }
        mapGoiTap.remove(id);
        return true;
    }

    @Override
    public List<GoiTap> getAllGoiTap() {
        return new ArrayList<>(mapGoiTap.values());
    }

    @Override
    public Optional<GoiTap> findByIdGoiTap(String maGT) {
        return Optional.ofNullable(mapGoiTap.get(maGT));
    }
}
