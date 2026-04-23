package HeThongQuanLyRapChieuPhim.service;

import HeThongQuanLyRapChieuPhim.model.Phim;
import HeThongQuanLyRapChieuPhim.model.VeXemPhim;
import HeThongQuanLyRapChieuPhim.repisitory.PhimRepositoryIpml;
import HeThongQuanLyRapChieuPhim.repisitory.VeXemPhimPositoryipml;

import java.util.*;
import java.util.stream.Collectors;

public class QLRapPhimService {
    private PhimRepositoryIpml pipml;
    private VeXemPhimPositoryipml vipml;

    public QLRapPhimService(PhimRepositoryIpml pipml,VeXemPhimPositoryipml vipml){
        this.pipml = pipml;
        this.vipml = vipml;
    }
    ///  QUản lý phim
    public boolean themPhim(Phim p){
        return pipml.addPhim(p);
    }
    public boolean deletePhim(String id){
        return pipml.deletePhim(id);
    }
    public List<Phim> dsPhim(){
       return pipml.getAllPhim();
    }
    public Optional<Phim> TimKiemPhim(String maPhim){
        return pipml.findById(maPhim);
    }
    /// Quản lý Vé xem phim
    public boolean themVeXemPhim(VeXemPhim vxp){
        return vipml.addVeXemPhim(vxp);
    }
    public boolean deleteVeXemP(String id){
        return vipml.deleteVeXemPhim(id);
    }
    public List<VeXemPhim> dsVeXemPhim(){
        return vipml.getAllVeXemPhim();
    }
    public Optional<VeXemPhim> timKiemVeXemPhim(String maVeXemPhim){
        return vipml.findByIdVXP(maVeXemPhim);
    }
    public double tinhTongTien(String maP,int soluongghe){
        Phim p =  pipml.findById(maP).get();
        return soluongghe * p.getGiaVeCoBan();
    }
    public Map<String,Integer> ThongKePhimHot(){
        return vipml.getAllVeXemPhim().stream().collect(Collectors.groupingBy(
            VeXemPhim::getMaPhim,
                TreeMap::new,
                Collectors.summingInt(VeXemPhim::getSoLuongGhe)
        )).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e->Map.of(e.getKey(),e.getValue()))
                .orElse(Collections.emptyMap());
    }
    public double TinhDoanhThuTheoThang(int thang){
        return vipml.getAllVeXemPhim().stream().
                filter(veXemPhim -> veXemPhim.getNgayChieu().getMonthValue() == thang)
                .mapToDouble(VeXemPhim::getTongTien).sum();
    }
}
