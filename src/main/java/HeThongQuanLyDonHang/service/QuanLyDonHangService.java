package HeThongQuanLyDonHang.service;

import HeThongQuanLyDonHang.Main;
import HeThongQuanLyDonHang.model.*;
import HeThongQuanLyDonHang.respository.IDonHang;
import HeThongQuanLyDonHang.respository.IKhachHang;
import HeThongQuanLyDonHang.respository.ISanPham;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

public class QuanLyDonHangService {
    private final IKhachHang ikh;
    private final ISanPham isp;
    private final IDonHang idh;

    public QuanLyDonHangService(IKhachHang ikh, ISanPham isp, IDonHang idh){
        this.ikh = ikh;
        this.isp = isp;
        this.idh = idh;
    }
    // -------------- Khách hàng ----------------
    public boolean addKH(KhachHang kh){
        return ikh.addKhachHang(kh);
    }
    public boolean deleteKh(String id){
        return ikh.deleteKhachHang(id);
    }
    public List<KhachHang> listKhachHang(){
        return ikh.getAllKhachHang();
    }
    public boolean kiemTraKh(String makh){
        return ikh.kiemTraKhachHang(makh);
    }
    //--------------- Sản phẩm -------------------
    public boolean addSanPham(SanPham sp){
        return isp.addSanPham(sp);
    }
    public boolean deleteSanPham(String id){
        return isp.deleteSanPham(id);
    }
    public List<SanPham> listSanPham(){
        return isp.getAllSanPham();
    }
    // ----------------- Đơn hàng--------------------
    public boolean addDHang(DonHang dh){
        Optional<KhachHang> khOkh = ikh.findbyIDKH(dh.getMaKhachHang());
        if (khOkh.isEmpty()){
            return false;
        }
        if (khOkh.get().getTrangThai().equals(TrangThaiKh.BI_KHOA)){
            return false;
        }
        Map<SanPham,Integer> danhSachSPTru = new HashMap<>();
        for (ChiTietDonHang ctdh: dh.getDanhSachChiTiet()){
            String masp = ctdh.getMaSanPham();
            int soluong = ctdh.getSoLuong();
            Optional<SanPham> spOpt = isp.findByid(masp);
            if(spOpt.isEmpty()){
                return false;
            }
            SanPham sp = spOpt.get();
            if (sp.getTrangThai().equals(TrangThaiSanPham.NGUNG_KINH_DOANH)){
                return false;
            }
            if (sp.getSoLuongTon() < soluong){
                return false;
            }
            danhSachSPTru.put(sp, ctdh.getSoLuong());
        }
        for (Map.Entry<SanPham,Integer> map: danhSachSPTru.entrySet()){
            SanPham sp = map.getKey();// lấy key
            int soluong = map.getValue();// laya giá trị của key.
            isp.updateSoLuong(sp.getMaSanPham(),sp.getSoLuongTon() - soluong);
        }
        if (!idh.addDonHang(dh)){
            for (Map.Entry<SanPham,Integer> map : danhSachSPTru.entrySet()){
                SanPham sp = map.getKey();
                int soLuong = map.getValue();
                isp.updateSoLuong(sp.getMaSanPham(),sp.getSoLuongTon() + soLuong);
            }
            return false;
        }
        return true;
    }

    public boolean thanhToanDonHang(String id){
        Optional<DonHang> dhOpt = idh.layDHTheoMa(id);
        if (dhOpt.isEmpty()){
            return false;
        }
        DonHang dh = dhOpt.get();
        Optional<KhachHang> khOpt = ikh.findbyIDKH(dh.getMaKhachHang());
        if (khOpt.isEmpty()){
            return false;
        }
        KhachHang kh = khOpt.get();
        if (kh.getTrangThai().equals(TrangThaiKh.BI_KHOA)){
            return false;
        }
        if (!dh.getTrangThai().equals(TrangThaiDonHang.MOI_TAO)){
            return false;
        }else {
            idh.updateTTDonHang(id, TrangThaiDonHang.DA_THANH_TOAN);
            ikh.capNhatTongTienDaMuaCuaKhach(dh.getMaKhachHang(),kh.getTongTienDamua()+ dh.getTongTien());
            return true;
        }
    }

    public boolean huyDonHang(String id) {
        Optional<DonHang> dhOpt = idh.layDHTheoMa(id);
        if (dhOpt.isEmpty()) return false;

        DonHang dh = dhOpt.get();

        if (dh.getTrangThai() == TrangThaiDonHang.DA_THANH_TOAN ||
                dh.getTrangThai() == TrangThaiDonHang.DA_HUY) {
            return false;
        }

        for (ChiTietDonHang ctdh : dh.getDanhSachChiTiet()) {

            Optional<SanPham> spOpt = isp.findByid(ctdh.getMaSanPham());
            if (spOpt.isEmpty()) return false;

            SanPham sp = spOpt.get();

            isp.updateSoLuong(
                    sp.getMaSanPham(),
                    sp.getSoLuongTon() + ctdh.getSoLuong()
            );
        }

        idh.updateTTDonHang(id, TrangThaiDonHang.DA_HUY);
        return true;
    }
    public List<DonHang> getallDH(){
        return idh.getAllDonHang();
    }
    public Map<String,Double> top3KH(){
        Map<String, Double> maptop3 = new LinkedHashMap<>();
        List<KhachHang> listkhGiamDan = ikh.getAllKhachHang().stream().sorted(Comparator.comparing(KhachHang::getTongTienDamua).reversed())
                .limit(3).toList();
        for (KhachHang kh: listkhGiamDan){
            maptop3.put(kh.getMaKhachHang(),kh.getTongTienDamua());
        }
        return maptop3;
    }
    public Map<LocalDate,Double> DoanhThuTheoNgay(){
        return idh.getAllDonHang().stream()
                .collect(Collectors.groupingBy(// gom nhóm theo ngày
                        DonHang::getNgayDat,
                        TreeMap::new,// tạo mới tree map để khi lưu vaào ngày dạng tăng dần.
                        Collectors.summingDouble(DonHang::getTongTien) // Tính tổng tền
                ));
    }
    public Map<String,Integer> SanPhamBanChayNhat(){
        return idh.getAllDonHang().stream()
                .flatMap(donHang -> donHang.getDanhSachChiTiet().stream())// trải tất cả List danh sách chi tiết vào 1 danh sách.
                .collect(Collectors.groupingBy(
                        ChiTietDonHang::getMaSanPham,// gom nhóm theo mã sản phẩm
                        Collectors.summingInt(ChiTietDonHang::getSoLuong)// tự cộng dồn số!
                ));
    }
    public double tinhTongTienDH(List<ChiTietDonHang> list){
        return list.stream().mapToDouble(ChiTietDonHang::getThanhTien).sum();
    }
    public double layDonGiaSp(String masp){
        return isp.layDonGiaSP(masp);
    }
}
