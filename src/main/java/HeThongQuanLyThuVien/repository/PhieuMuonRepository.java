package HeThongQuanLyThuVien.repository;

import HeThongQuanLyThuVien.model.PhieuMuon;
import HeThongQuanLyThuVien.model.Sach;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhieuMuonRepository implements IPhieuMuon{
    private final Map<String,PhieuMuon> mapPhieuMuon;
    private final ISach SachImpl;
    private final IDocGia DocGiaImpl;

    public PhieuMuonRepository(ISach sachImpl, IDocGia docGiaImpl){
        SachImpl = sachImpl;
        DocGiaImpl = docGiaImpl;
        this.mapPhieuMuon = new HashMap<>();
    }

    @Override
    public boolean addPhieuMuon(PhieuMuon p) {
        if (mapPhieuMuon.containsKey(p.getMaPhieu())) {
            return false;
        }

        // 2. Sách không tồn tại
        if (!SachImpl.kTraSach(p.getMaSach())) {
            return false;
        }

        // 3. Độc giả không tồn tại
        if (!DocGiaImpl.KtraDocGia(p.getMaDocGia())) {
            return false;
        }

        mapPhieuMuon.put(p.getMaPhieu(),p);
        SachImpl.giamSoLuongSach(p.getMaSach());
        return true;
    }

    @Override
    public boolean traSach(String idPhieuMuon, LocalDate dateTraSach) {
        if (mapPhieuMuon.containsKey(idPhieuMuon)){
            mapPhieuMuon.get(idPhieuMuon).setNgayTra(dateTraSach);
            long soNgay = ChronoUnit.DAYS.between(
                    mapPhieuMuon.get(idPhieuMuon).getHanTra(),
                    dateTraSach
            );

            if (soNgay > 0) {
                mapPhieuMuon.get(idPhieuMuon).setTienPhat(soNgay * 5000);
            } else {
                mapPhieuMuon.get(idPhieuMuon).setTienPhat(0);
            }
            return true;
        }
        return false;
    }

    @Override
    public List<PhieuMuon> getAllPhieuMuon() {
        return new ArrayList<>(mapPhieuMuon.values());
    }
}
