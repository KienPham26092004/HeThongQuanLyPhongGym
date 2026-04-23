package HeThongQuanLyThuVien.repository;

import HeThongQuanLyThuVien.model.Sach;

import java.util.*;

public class SachRepositoryImpl implements ISach{
    private final Map<String,Sach> mapSach;
    public SachRepositoryImpl(){
        this.mapSach = new HashMap<>();
    }
    @Override
    public boolean addSach(Sach s) {
        if (mapSach.containsKey(s.getMaSach())){
            return false;
        }
        mapSach.put(s.getMaSach(),s);
        return true;
    }

    @Override
    public boolean deleteSach(String id) {
        if(mapSach.containsKey(id)){
            mapSach.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Sach> getAllSach() {
        return new ArrayList<>(mapSach.values());
    }

    @Override
    public Optional<Sach> SachConHang(String id) {
        return Optional.ofNullable(mapSach.get(id)).filter(sach -> sach.getSoLuongTon() > 0);
    }

    @Override
    public boolean kTraSach(String id) {
        return mapSach.containsKey(id);
    }

    @Override
    public void tangSoLuongSach(String idSach) {
        int soluong =  mapSach.get(idSach).getSoLuongTon();
        mapSach.get(idSach).setSoLuongTon(soluong++);
    }

    @Override
    public boolean giamSoLuongSach(String idSach) {
        int soluong = mapSach.get(idSach).getSoLuongTon();
        if (soluong > 0){
            mapSach.get(idSach).setSoLuongTon(soluong--);
            return true;
        }
        return false;
    }
}
