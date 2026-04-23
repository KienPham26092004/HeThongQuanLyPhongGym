package HeThongQuanLyPhongTapGym.service;

import HeThongQuanLyPhongTapGym.model.*;
import HeThongQuanLyPhongTapGym.repisitory.IDangKyGoiRepository;
import HeThongQuanLyPhongTapGym.repisitory.IGoiTapRepository;
import HeThongQuanLyPhongTapGym.repisitory.IHoiVienRepository;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class HTPhongGymService {
    private final IHoiVienRepository Ihv;
    private final IGoiTapRepository Igt;
    private final IDangKyGoiRepository Idkgt;

    public HTPhongGymService(IHoiVienRepository Ihv, IGoiTapRepository Igt, IDangKyGoiRepository Idkgt){
        this.Ihv = Ihv;
        this.Igt = Igt;
        this.Idkgt = Idkgt;
    }

    //----------- HỘI VIÊN -----------
    public boolean addHV(HoiVien hv){
        return Ihv.addHoiVien(hv);
    }
    public boolean deleteHV(String mahv){
        return Ihv.deleteHoiVien(mahv);
    }
    public List<HoiVien> getallHV(){
        return Ihv.getAllHoiVien();
    }

    //----------- GÓI TẬP ------------
    public boolean addGoiT(GoiTap gt){
        return Igt.addGoiTap(gt);
    }
    public boolean deleteGT(String id){
        return Igt.deleteGoiTap(id);
    }
    public List<GoiTap> getAllGt(){
        return Igt.getAllGoiTap();
    }

    //----------- ĐĂNG KÝ GÓI TÂP ------------
    public boolean addDangKyGoiT(DangKyGoi dkg){
        Optional<HoiVien> HvOpt = Ihv.findByIDhV(dkg.getMaHoiVien());
        if (HvOpt.isEmpty()){
            return false;
        }
        if (HvOpt.get().getTrangThai().equals(TrangThaiHoiVien.BI_KHOA)){
            return false;
        }
        Optional<GoiTap> GtOpt = Igt.findByIdGoiTap(dkg.getMaGoi());
        if (GtOpt.isEmpty()){
            return false;
        }
        if (GtOpt.get().getTrangThai().equals(TrangThaiGoiTap.NGUNG_BAN)){
            return false;
        }
        return Idkgt.addDangKyGoi(dkg);
    }
    public boolean deleteDKG(String id){
        return Idkgt.deleteDangKyGoi(id);
    }
    public List<DangKyGoi> getAllDKyGoi(){
        return Idkgt.getAllDangKyGoi();
    }
    public boolean thanhToanDangKy(String dkg){
        Optional<DangKyGoi> dkgOpt = Idkgt.findById(dkg);
        if (dkgOpt.isEmpty()) return false;

        if (!dkgOpt.get().getTrangThai().equals(TrangThaiDangKyGoi.MOI_TAO)) return false;

        String magoi = dkgOpt.get().getMaGoi();

        Optional<HoiVien> hvOpt = Ihv.findByIDhV(dkgOpt.get().getMaHoiVien());

        if (hvOpt.isEmpty()) return false;

        String mahv = hvOpt.get().getMaHoiVien();

        double tiencuhv = hvOpt.get().getTongTienDaDong();

        if (hvOpt.get().getTrangThai().equals(TrangThaiHoiVien.BI_KHOA)) return false;

        Idkgt.updateTrangThai(dkg,TrangThaiDangKyGoi.DA_THANH_TOAN);

        Optional<GoiTap> goiOpt = Igt.findByIdGoiTap(magoi);
        if (goiOpt.isEmpty()) return false;

        double tongTien = tiencuhv + goiOpt.get().getGia();

        Ihv.updateTienHv(mahv,tongTien);
        return true;
    }
    public boolean huyDangKy(String madkg){
        Optional<DangKyGoi> dkgOpt = Idkgt.findById(madkg);
        if (dkgOpt.isEmpty()) return false;
        if (dkgOpt.get().getTrangThai().equals(TrangThaiDangKyGoi.DA_THANH_TOAN))return false;
        Idkgt.updateTrangThai(madkg,TrangThaiDangKyGoi.DA_HUY);
        return true;
    }
    public List<HoiVien> top3(){
        return Ihv.getAllHoiVien().stream().sorted(Comparator.comparingDouble(HoiVien::getTongTienDaDong).reversed())
                .limit(3).toList();
    }
    public Map<LocalDate, Double> thongKeDTTheoNgay(){
        List<DangKyGoi> list = Idkgt.getAllDangKyGoi();
        return list.stream().filter(dangKyGoi -> dangKyGoi.getTrangThai().equals(TrangThaiDangKyGoi.DA_THANH_TOAN))
                .collect(Collectors.groupingBy(
                        DangKyGoi::getNgayDangKy,
                        TreeMap::new,
                        Collectors.summingDouble(dk -> Igt.findByIdGoiTap(dk.getMaGoi()).get().getGia())
                ));
    }
    public Optional<Map.Entry<String, Long>> GoiTapDKNhieuNhat(){
        return Idkgt.getAllDangKyGoi().stream().collect(Collectors.groupingBy(
           DangKyGoi::getMaGoi,
           Collectors.counting()
        )).entrySet().stream().max(Map.Entry.comparingByValue());
    }
    public int getThoiHanGoiTap(String magoi){
        Optional<GoiTap> gtOpt = Igt.findByIdGoiTap(magoi);
        return gtOpt.get().getThoihanThang();
    }
}