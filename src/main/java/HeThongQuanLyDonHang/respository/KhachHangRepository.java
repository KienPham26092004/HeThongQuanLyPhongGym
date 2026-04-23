package HeThongQuanLyDonHang.respository;

import HeThongQuanLyDonHang.model.KhachHang;

import java.util.*;

public class KhachHangRepository implements IKhachHang {
    private final Map<String, KhachHang> mapkh;

    public KhachHangRepository(){
        this.mapkh = new HashMap<>();
    }

    @Override
    public boolean addKhachHang(KhachHang kh) {
        if (mapkh.containsKey(kh.getMaKhachHang())){
            return false;
        }
        mapkh.put(kh.getMaKhachHang(), kh);
        return true;
    }

    @Override
    public boolean deleteKhachHang(String id) {
        if (mapkh.containsKey(id)){
            mapkh.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public List<KhachHang> getAllKhachHang() {
        return new ArrayList<>(mapkh.values());
    }

    @Override
    public boolean kiemTraKhachHang(String id) {
        return mapkh.containsKey(id);
    }

    @Override
    public void capNhatTongTienDaMuaCuaKhach(String makh, double tienmuamoi) {
        mapkh.get(makh).setTongTienDamua(tienmuamoi);
    }

    @Override
    public Optional<KhachHang> findbyIDKH(String makh) {
        return Optional.ofNullable(mapkh.get(makh));
    }
}
