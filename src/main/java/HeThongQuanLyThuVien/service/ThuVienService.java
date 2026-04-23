package HeThongQuanLyThuVien.service;

import HeThongQuanLyThuVien.model.DocGia;
import HeThongQuanLyThuVien.model.PhieuMuon;
import HeThongQuanLyThuVien.model.Sach;
import HeThongQuanLyThuVien.repository.IDocGia;
import HeThongQuanLyThuVien.repository.IPhieuMuon;
import HeThongQuanLyThuVien.repository.ISach;

import java.time.LocalDate;
import java.util.*;

public class ThuVienService {
    private final ISach s;
    private final IDocGia dg;
    private final IPhieuMuon pm;

    public ThuVienService(ISach s, IDocGia dg, IPhieuMuon pm) {
        this.s = s;
        this.dg = dg;
        this.pm = pm;
    }
    // ------------ BOOK ------------
    public boolean addBooks(Sach sach){
        return s.addSach(sach);
    }
    public boolean deleteBooks(String id){
        return s.deleteSach(id);
    }
    public List<Sach> getAllbook(){
        return s.getAllSach();
    }
    public List<Sach> sortedBook(){
        return s.getAllSach().stream().sorted(Comparator.comparing(Sach::tinhGiaTri)).toList();
    }
    public Optional<Sach> findIDBookConHang(String id){
        return s.SachConHang(id);
    }
    //------------ DOC GIA ------------
    public boolean addReader(DocGia docGia){
        return dg.addDocGia(docGia);
    }
    public boolean deleteReader(String id){
        return dg.deleteDocGia(id);
    }
    public List<DocGia> getAllReader(){
        return dg.getAllDocGia();
    }
    // ---------- MUON SACH / TRẢ SÁCH -----------
    public boolean muonBook(PhieuMuon p){
        return pm.addPhieuMuon(p);
    }
    public boolean traSach(String idPhieuMuon, LocalDate dateTraSach){
        return pm.traSach(idPhieuMuon, dateTraSach);
    }
    public double tongTienPhatAllReader(){
        return pm.getAllPhieuMuon().stream().mapToDouble(PhieuMuon::getTienPhat).sum();
    }
    public List<String> sachDangDuocMuon(){
        return new ArrayList<>((Collection) pm.getAllPhieuMuon().stream().map(PhieuMuon::getMaSach));
    }
    public Map<String,Integer> top3docGia(){
        Map<String,Integer> map = new HashMap<>();
        for (PhieuMuon phieuMuon: pm.getAllPhieuMuon()){
            String madg = phieuMuon.getMaDocGia();
            map.put(madg, (int) pm.getAllPhieuMuon().stream().filter(phieuMuon1 -> phieuMuon1.getMaDocGia().equals(madg)).count() - 1);
        }
        return (Map<String, Integer>) map.entrySet().stream().sorted(Map.Entry.<String, Integer> comparingByValue().reversed()).limit(3);
    }
}
