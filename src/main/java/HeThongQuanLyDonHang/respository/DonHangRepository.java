package HeThongQuanLyDonHang.respository;

import HeThongQuanLyDonHang.model.DonHang;
import HeThongQuanLyDonHang.model.TrangThaiDonHang;

import java.util.*;

public class DonHangRepository implements IDonHang{
    private Map<String, DonHang> mapdh;

    public DonHangRepository(){
        this.mapdh = new HashMap<>();
    }

    @Override
    public boolean addDonHang(DonHang dh) {
        if (mapdh.containsKey(dh.getMaDonHang())){
            return false;
        }
        mapdh.put(dh.getMaDonHang(),dh);
        return true;
    }

    @Override
    public List<DonHang> getAllDonHang() {
        return new ArrayList<>(mapdh.values());
    }


    @Override
    public void updateTTDonHang(String id, TrangThaiDonHang tt) {
        mapdh.get(id).setTrangThai(tt);
    }

    @Override
    public Optional<DonHang> layDHTheoMa(String madh) {
        return Optional.ofNullable(mapdh.get(madh));
    }
}
