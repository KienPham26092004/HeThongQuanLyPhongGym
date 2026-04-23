package HeThongQuanLyRapChieuPhim.views;

import HeThongQuanLyRapChieuPhim.model.Phim;
import HeThongQuanLyRapChieuPhim.model.VeXemPhim;
import HeThongQuanLyRapChieuPhim.model.theLoai;
import HeThongQuanLyRapChieuPhim.repisitory.PhimRepositoryIpml;
import HeThongQuanLyRapChieuPhim.repisitory.VeXemPhimPositoryipml;
import HeThongQuanLyRapChieuPhim.service.QLRapPhimService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class ThucThiQLRapCHieuPhim {
    private final Scanner sc = new Scanner(System.in);
    public void menu(){
        PhimRepositoryIpml pipml = new PhimRepositoryIpml();
        VeXemPhimPositoryipml vipml = new VeXemPhimPositoryipml();
        QLRapPhimService qlRapService = new QLRapPhimService(pipml,vipml);
        int luachon = 0;
        int chon = 0;
        do {
            System.out.println("================ MENU =================");
            System.out.println("1. Thêm phim mới.");
            System.out.println("2. Xóa phim.");
            System.out.println("3. Tìm kiếm phim.");
            System.out.println("4. Hiển thị danh sách phim.");
            System.out.println("5. Bán vé xem phim");
            System.out.println("6. Xóa vé xem phim.");
            System.out.println("7. Tìm kiếm vé xem phim.");
            System.out.println("8. Hiển thị danh sách vé xem phim.");
            System.out.println("9. Thống kê phim HOT nhất.");
            System.out.println("10. Tính doanh thu theo tháng.");
            System.out.println("0. Thoát chương trình.....");
            System.out.print("Nhập lựa chọn: ");
            try {
                luachon = sc.nextInt();
                sc.nextLine();
                switch (luachon){
                    case 1:
                        System.out.print("Nhập số lượng phim muốn thêm : ");
                        int n = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < n; i++) {
                            System.out.println("Nhập phim thứ "+(i+1)+".");
                            System.out.print("Nhập mã phim: ");
                            String maPhim = sc.nextLine();
                            System.out.print("Nhập tên phim: ");
                            String tenPhim = sc.nextLine();
                            System.out.println("Chọn thể loại phim.");
                            theLoai tl = null;
                            do {
                                System.out.println("1. Hành động");
                                System.out.println("2. Hài hước");
                                System.out.println("3. Kinh dị");
                                System.out.println("4. Tinh cảm");
                                System.out.print("Chọn: ");
                                try {
                                    chon = sc.nextInt();
                                    sc.nextLine();
                                    switch (chon){
                                        case 1:
                                            tl = theLoai.HANH_DONG;
                                            break;
                                        case 2:
                                            tl = theLoai.HAI_HUOC;
                                            break;
                                        case 3:
                                            tl = theLoai.KINH_DI;
                                            break;
                                        case 4:
                                            tl = theLoai.TINH_CAM;
                                            break;
                                        default:
                                            System.out.println("Lựa chọn của bạn không hợp lệ !!!!!");
                                    }
                                }catch (Exception e){
                                    System.out.println("Xảy ra lỗi !!!!!");
                                    sc.nextLine();
                                }
                            }while (chon != 0);
                            System.out.print("Nhập giá vé cơ bản: ");
                            double giavecb = sc.nextDouble();
                            sc.nextLine();
                            Phim p = new Phim(maPhim,tenPhim,tl,giavecb);
                            if (qlRapService.themPhim(p)){
                                System.out.println("Thêm phim thành công !!!");
                            }else {
                                System.out.println("Phim này đã tồn tại hoặc thêm phim không hợp lệ !!!");
                            }
                        }
                        break;
                    case 2:
                        System.out.print("Nhập mã phim xóa: ");
                        String mapXoa = sc.nextLine().trim();
                        if (qlRapService.deletePhim(mapXoa)){
                            System.out.println("Xóa thành công !!!");
                        }else {
                            System.out.println("Xóa không thành công !!!");
                        }
                        break;
                    case 3:
                        System.out.print("Nhập mã phim muốn tìm: ");
                        String map = sc.nextLine().trim();
                        Optional<Phim> phimmm = qlRapService.TimKiemPhim(map);
                        Phim p = phimmm.get();
                        System.out.print("Mã phim: " + p.getMaPhim());
                        System.out.print("Tên phim: "+p.getTenPhim());
                        System.out.print("Thể loại: "+p.getTheloai());
                        System.out.println("Giá vé: "+String.format("%,.0f",p.getGiaVeCoBan())+" VNĐ");
                        System.out.println();
                        break;
                    case 4:
                        System.out.println("--------- DANH SÁCH PHIM ---------");
                        for (Phim ph: qlRapService.dsPhim()){
                            System.out.print("Mã phim: "+ph.getMaPhim());
                            System.out.print("Tên phim: "+ph.getTenPhim());
                            System.out.print("Thể loại: "+ph.getTheloai());
                            System.out.println("Giá vé: "+String.format("%,.0f",ph.getGiaVeCoBan())+" VNĐ");
                            System.out.println();
                        }
                        break;
                    case 5:
                        System.out.println("-------- DANH SÁCH CÁC PHIM --------");
                        for (Phim phim: qlRapService.dsPhim()){
                            System.out.print("Mã phim: "+phim.getMaPhim());
                            System.out.print("Tên phim: "+phim.getTenPhim());
                            System.out.print("Thể loại: "+phim.getTheloai());
                            System.out.println("Giá vé: "+String.format("%,.0f",phim.getGiaVeCoBan())+" VNĐ");
                            System.out.println();
                        }
                        System.out.print("Nhập số ve xem phim thêm: ");
                        int m = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < m; i++) {
                            System.out.println("Nhập vào vé xem phim thứ "+(i+1)+".");
                            System.out.print("Nhập mã vé phim: ");
                            String maVeXemPhim = sc.nextLine();
                            System.out.print("Chọn mã phim: ");
                            String maphim = sc.nextLine();
                            System.out.print("Nhập tên khách hàng: ");
                            String tenkh = sc.nextLine().trim();
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                            String ngayChieu = sc.nextLine().trim();
                            LocalDate dateChieu = LocalDate.parse(ngayChieu,formatter);
                            System.out.print("Nhập số lượng ghế: ");
                            int soluong = sc.nextInt();
                            sc.nextLine();
                            VeXemPhim vxp = new VeXemPhim(maVeXemPhim,maphim,tenkh,dateChieu,soluong,qlRapService.tinhTongTien(maphim,soluong));
                            if (qlRapService.themVeXemPhim(vxp)){
                                System.out.println("Thêm vé thành công !!!");
                            }else {
                                System.out.println("Vé này đã tồn tại hoặc xảy ra lỗi khi thêm !!!");
                            }
                        }
                        break;
                    case 6:
                        System.out.print("Nhaapj mã vé xem phim muốn xóa: ");
                        String maVeXP = sc.nextLine().trim();
                        if (qlRapService.deleteVeXemP(maVeXP)){
                            System.out.println("Xóa thàNh công !!!");
                        }else {
                            System.out.println("Xóa thất bại !!!");
                        }
                        break;
                    case 7:
                        System.out.print("Nhập mã vé xem phim muốn tìm: ");
                        String mave = sc.nextLine().trim();
                        Optional<VeXemPhim> vexp = qlRapService.timKiemVeXemPhim(mave);
                        List<VeXemPhim> veXP = vexp.stream().toList();
                        for (VeXemPhim v:veXP){
                            System.out.println("Mã vé: "+v.getMaVe());
                            System.out.println("Mã phim: "+v.getMaPhim());
                            System.out.println("Tên khách hàng: "+v.getTenKhachHang());
                            System.out.println("Ngày chiếu: "+v.getNgayChieu());
                            System.out.println("Số lượng ghế: "+v.getSoLuongGhe());
                            System.out.println("Tổng tiền: "+v.getTongTien());
                            System.out.println();
                        }
                        break;
                    case 8:
                        System.out.println("======== DANH SÁCH VÉ XEM PHIM ========");
                        for (VeXemPhim vsp: qlRapService.dsVeXemPhim()){
                            System.out.println("Mã vé: "+vsp.getMaVe());
                            System.out.println("Mã phim: "+vsp.getMaPhim());
                            System.out.println("Tên khách hàng: "+vsp.getTenKhachHang());
                            System.out.println("Ngày chiếu: "+vsp.getNgayChieu());
                            System.out.println("Số lượng ghế: "+vsp.getSoLuongGhe());
                            System.out.println("Tổng tiền: "+vsp.getTongTien());
                            System.out.println();
                        }
                        break;
                    case 9:
                        System.out.println("-------- Phim HOT nhất ---------");
                        for (Map.Entry<String,Integer> mapp : qlRapService.ThongKePhimHot().entrySet()){
                            System.out.print("Mã phim: "+mapp.getKey()+" - Số lượng ghế: "+mapp.getValue());
                        }
                        break;
                    case 10:
                        System.out.print("Nhập vào tháng: ");
                        int thang = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Tổng doanh thu tháng "+thang+" là: "+qlRapService.TinhDoanhThuTheoThang(thang));
                        break;
                    case 0:
                        System.out.println("Đang thoát chương trình.......");
                        break;
                    default:
                        System.out.println("Lựa chọn của bạn không hợp lệ !!!");
                }
            }catch (Exception e){
                System.out.println("Lựa chọn phải la số !!!"+e.getMessage());
                sc.nextLine();
            }
        }while (luachon != 0);
    }
}
