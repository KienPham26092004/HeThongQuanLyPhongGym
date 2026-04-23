package HeThongQuanLyDonHang.respository;

import HeThongQuanLyDonHang.model.SanPham;

import java.util.*;

public class SanPhamRepository implements ISanPham {
    private final Map<String,SanPham> mapsp;

    public SanPhamRepository(){
        this.mapsp = new HashMap<>();
    }

    @Override
    public boolean addSanPham(SanPham sp) {
        if (mapsp.containsKey(sp.getMaSanPham())){
            return false;
        }
        mapsp.put(sp.getMaSanPham(),sp);
        return true;
    }

    @Override
    public boolean deleteSanPham(String id) {
        if (mapsp.containsKey(id)){
            mapsp.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public List<SanPham> getAllSanPham() {
        return new ArrayList<>(mapsp.values());
    }

    @Override
    public void updateSoLuong(String id, int soLuongMoi) {
        mapsp.get(id).setSoLuongTon(soLuongMoi);
    }

    @Override
    public Optional<SanPham> findByid(String masp) {
        return Optional.ofNullable(mapsp.get(masp));
    }

    @Override
    public double layDonGiaSP(String idsp) {
        return mapsp.get(idsp).getGia();
    }
}
