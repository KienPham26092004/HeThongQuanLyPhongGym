package HeThongQuanLyDonHang.view;

import HeThongQuanLyDonHang.model.*;
import HeThongQuanLyDonHang.respository.*;
import HeThongQuanLyDonHang.service.QuanLyDonHangService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ThucThiQLDH {
    private final Scanner sc = new Scanner(System.in);
    public void menu(){
        IKhachHang ikh = new KhachHangRepository();
        ISanPham isp = new SanPhamRepository();
        IDonHang idh = new DonHangRepository();
        QuanLyDonHangService qldh = new QuanLyDonHangService(ikh,isp,idh);
        int luachon = 0;
        do {
            System.out.println("=================MENU==================");
            System.out.println("1. Thêm sản phẩm.");
            System.out.println("2. Hiên thị tất cả sản phẩm.");
            System.out.println("3. Xóa sản phẩm.");
            System.out.println("4. Thêm khách hàng.");
            System.out.println("5. Xóa khách hàng.");
            System.out.println("6. Hiển thị tất cả khách hàng.");
            System.out.println("7. Tạo đơn hàng.");
            System.out.println("8. Hiển thị tất cả đơn hàng.");
            System.out.println("9. Thanh toán đơn.");
            System.out.println("10. Hủy đơn.");
            System.out.println("11. Top 3 khách hàng mua nhiều nhất.");
            System.out.println("12. Doanh thu theo ngày.");
            System.out.println("13. Sản phẩm bán chạy nhất.");
            System.out.println("0. Thoát chương trình....");
            System.out.print("Nhập lựa chọn: ");
            try {
                luachon = sc.nextInt();
                sc.nextLine();
                switch (luachon){
                    case 1:
                        System.out.print("Nhập vào số sản phẩm thêm: ");
                        int n = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < n; i++) {
                            System.out.println("Nhập sản phẩm thứ "+(i+1)+".");
                            System.out.print("Nhập mã sản phẩm: ");
                            String maSanPham = sc.nextLine();
                            System.out.print("Nhập tên sản phẩm: ");
                            String tenSanPham = sc.nextLine();
                            System.out.print("Nhập giá: ");
                            double gia = sc.nextDouble();
                            System.out.print("Nhập số lượng tồn: ");
                            int soLuongTon = sc.nextInt();
                            sc.nextLine();
                            TrangThaiSanPham trangThai = TrangThaiSanPham.CON_HANG;
                            SanPham sp = new SanPham(maSanPham,tenSanPham,gia,soLuongTon,trangThai);
                            if (qldh.addSanPham(sp)){
                                System.out.println("Thêm sản phẩm thành công !");
                            }else {
                                System.out.println("=> LỖI: Lỗi khi thêm sản phẩm !!!!");
                            }
                            System.out.println();
                        }
                        break;
                    case 2:
                        System.out.println("--------------- DANH SÁCH SẢN PHẨM ---------------");
                        for (SanPham sp: qldh.listSanPham()){
                            System.out.println("Mã sản phẩm: "+ sp.getMaSanPham());
                            System.out.println("Tên sản phẩm: "+ sp.getTenSanPham());
                            System.out.println("Giá: "+ String.format("%,.0f",sp.getGia())+" VNĐ");
                            System.out.println("Số lượng tồn: "+ sp.getSoLuongTon());
                            System.out.println("Trạng thái: "+sp.getTrangThai());
                            System.out.println();
                        }
                        break;
                    case 3:
                        System.out.print("Nhập mã sản phẩm muốn xóa: ");
                        String maSp = sc.nextLine();
                        if (qldh.deleteSanPham(maSp)){
                            System.out.println("Xóa sản phẩm thành công !!!");
                        }else {
                            System.out.println("=> LỖI: Xóa sản phẩm không thành công !!!");
                        }
                        break;
                    case 4:
                        System.out.print("Nhập số khách hàng muốn thêm: ");
                        int m = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < m; i++) {
                            System.out.println("Nhập vào khách hàng thứ "+(i+1)+".");
                            System.out.print("Nhập mã khách hàng: ");
                            String maKhachHang = sc.nextLine();
                            System.out.print("Nhập họ tên: ");
                            String hoTen = sc.nextLine();
                            System.out.print("Số điện thoại: ");
                            String soDienThoai = sc.nextLine();
                            TrangThaiKh trangThai = TrangThaiKh.HOAT_DONG;
                            KhachHang kh = new KhachHang(maKhachHang,hoTen,soDienThoai,0,trangThai);
                            if (qldh.addKH(kh)){
                                System.out.println("Thêm khách hàng thành công !");
                            }else {
                                System.out.println("=> LỖI: Lỗi khi thêm khách hàng !!!");
                            }
                            System.out.println();
                        }
                        break;
                    case 5:
                        System.out.print("Nhập mã khách hàng muốn xóa: ");
                        String makh = sc.nextLine();
                        if (qldh.deleteKh(makh)){
                            System.out.println("Xóa khách hàng thành công !");
                        }else {
                            System.out.println("=> LỖI: Xóa khách hàng không thành công !!!");
                        }
                        break;
                    case 6:
                        System.out.println("------------ DANH SÁCH KHÁCH HÀNG ------------");
                        for (KhachHang kh: qldh.listKhachHang()){
                            System.out.println("Mã khách hàng: "+kh.getMaKhachHang());
                            System.out.println("Họ tên: "+ kh.getHoTen());
                            System.out.println("Số điện thoại: "+kh.getSoDienThoai());
                            System.out.println("Tổng tiền đã mua: "+String.format("%,.0f",kh.getTongTienDamua())+" VNĐ");
                            System.out.println("Trạng thái: "+kh.getTrangThai());
                            System.out.println();
                        }
                        break;
                    case 7:
                        System.out.print("Nhập vào số đơn hàng: ");
                        int soluong = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < soluong; i++) {
                            System.out.println("Nhập vào đơn hàng thứ "+(i+1)+".");
                            System.out.print("Nhập mã đơn hàng: ");
                            String maDonHang = sc.nextLine();
                            System.out.print("Nhập mã khách hàng: ");
                            String maKhachHang = sc.nextLine();
                            System.out.print("Nhập số sản phẩm mua: ");
                            int k = sc.nextInt();
                            sc.nextLine();
                            List<ChiTietDonHang> listChiTietDH = new ArrayList<>();
                            for (int j = 0; j < k; j++) {
                                System.out.println("Nhập sản phẩm thứ "+(j+1)+".");
                                System.out.print("Nhập mã sản phẩm: ");
                                String maSanPham = sc.nextLine();
                                System.out.print("Số lượng: ");
                                int soLuong = sc.nextInt();
                                sc.nextLine();
                                double donGiaTaiThoiDiemHienTaiMua = qldh.layDonGiaSp(maSanPham);
                                ChiTietDonHang ctdh = new ChiTietDonHang(maSanPham,soLuong,donGiaTaiThoiDiemHienTaiMua);
                                listChiTietDH.add(ctdh);
                                System.out.println();
                            }
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                            System.out.print("Nhập ngày đặt: ");
                            String dateDat = sc.nextLine();
                            LocalDate ngayDat = LocalDate.parse(dateDat,formatter);
                            TrangThaiDonHang trangThai = TrangThaiDonHang.MOI_TAO;
                            DonHang dh = new DonHang(maDonHang,maKhachHang,listChiTietDH,ngayDat,trangThai);
                            if (qldh.addDHang(dh)){
                                System.out.println("Tạo đơn hàng thành công !");
                            }else {
                                System.out.println("=> LỖI: Không tạo được đơn hàng !!!");
                            }
                            System.out.println();
                        }
                        break;
                    case 8:
                        System.out.println("------------ DANH SÁCH TẤT CẢ ĐƠN HÀNG -----------");
                        for (DonHang dh: qldh.getallDH()){
                            System.out.println("Mã đơn hàng: "+dh.getMaDonHang());
                            System.out.println("Mã khách hàng: "+dh.getMaKhachHang());
                            for (ChiTietDonHang chiTietDonHang: dh.getDanhSachChiTiet()){
                                System.out.println("Mã sản phẩm: "+chiTietDonHang.getMaSanPham());
                                System.out.println("Số lượng: "+chiTietDonHang.getSoLuong());
                                System.out.println("Đơn giá: "+chiTietDonHang.getDonGiaTaiThoiDiemHienTaiMua());
                                System.out.println("Thành tiền: "+chiTietDonHang.getThanhTien());
                                System.out.println();
                            }
                            System.out.println("Ngày đặt: "+dh.getNgayDat());
                            System.out.println("Trạng thái: "+dh.getTrangThai());
                            System.out.println("Tổng tiền: "+String.format("%,.0f",dh.getTongTien())+" VNĐ");
                        }
                        break;
                    case 9:
                        System.out.print("Nhập vào mã đơn hàng thanh toán: ");
                        String idDHTT = sc.nextLine();
                        if (qldh.thanhToanDonHang(idDHTT)){
                            System.out.println("Thanh toán thành công !");
                        }else {
                            System.out.println("=> Lỗi: Thanh toán không thành công !!!");
                        }
                        break;
                    case 10:
                        System.out.print("Nhập mã đơn muốn hủy: ");
                        String idDHHuy = sc.nextLine();
                        if (qldh.huyDonHang(idDHHuy)){
                            System.out.println("Hủy đơn thành công !");
                        }else {
                            System.out.println("=> LỖI: Xảy ra lỗi khi hủy đơn hàng !!!");
                        }
                        break;
                    case 11:
                        System.out.println("---------- TOP 3 KHÁCH HÀNG MUA NHIỀU NHẤT -----------");
                        System.out.println("Mã khách hàng             Tổng tiền(VNĐ)");
                        for (Map.Entry<String, Double> map: qldh.top3KH().entrySet()){
                            System.out.println(map.getKey()+" --- "+String.format("%,.0f",map.getValue()));
                        }
                        break;
                    case 12:
                        System.out.println("----------------- THỐNG KÊ DOANH THU THEO NGÀY -----------------");
                        System.out.println("dd/MM/yyyy      ||        Tổng tiền(VNĐ)");
                        for (Map.Entry<LocalDate,Double> mapdt: qldh.DoanhThuTheoNgay().entrySet()){
                            System.out.println(mapdt.getKey()+" --- ---- "+String.format("%,.0f",mapdt.getValue()));
                        }
                        break;
                    case 13:
                        System.out.println("----------- SẢN PHẨM BÁN CHẠY NHẤT -------------");
                        for (Map.Entry<String,Integer> mapp: qldh.SanPhamBanChayNhat().entrySet()){
                            System.out.println("Mã sản phẩm: "+mapp.getKey()+" -- -- -- Số Lượng: "+mapp.getValue());
                        }
                        break;
                    case 0:
                        System.out.println("Đang thoát chương trình......");
                        break;
                    default:
                        System.out.println("Lựa chọn của bạn không hợp lệ !!!");
                }
            } catch (Exception e) {
                System.out.println("Lựa chọn phải là số !!!"+e.getMessage());
                sc.nextLine();
            }
        }while (luachon!=0);
    }
}
