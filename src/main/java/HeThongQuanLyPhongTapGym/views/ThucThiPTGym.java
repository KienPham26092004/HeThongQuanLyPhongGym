package HeThongQuanLyPhongTapGym.views;

import HeThongQuanLyPhongTapGym.model.*;
import HeThongQuanLyPhongTapGym.repisitory.*;
import HeThongQuanLyPhongTapGym.service.HTPhongGymService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class ThucThiPTGym {
    private final Scanner sc = new Scanner(System.in);
    public void menu(){
        IHoiVienRepository ihv = new HoiVienRepositoryImpl();
        IGoiTapRepository igt = new GoiTapRepositoryImpl();
        IDangKyGoiRepository idk = new DangKyGoiRepositoryImpl();
        HTPhongGymService ht = new HTPhongGymService(ihv,igt,idk);
        int luachon = 0;
        do {
            System.out.println("=============MENU=============");
            System.out.println("1. Thêm hội viên.");
            System.out.println("2, Xóa hội viên.");
            System.out.println("3. Hiển thị danh sách hội viên.");
            System.out.println("4. Thêm gói tập.");
            System.out.println("5. Xóa gói tập.");
            System.out.println("6. Hiển thị danh sách gói tập.");
            System.out.println("7. Đăng ký gói.");
            System.out.println("8. Xóa đăng ký gói.");
            System.out.println("9. Thanh toán...");
            System.out.println("10. Hủy gói đăng ký.");
            System.out.println("11. Top 3 hội viên đóng tiền nhiều nhất.");
            System.out.println("12.Thống kê doanh thu theo ngày.");
            System.out.println("13.Gói tập được đăng ký nhiều nhất.");
            System.out.println("0. Đang thoát chương trình.....");
            System.out.print("Nhập lựa chọn: ");
            try {
                luachon = sc.nextInt();
                sc.nextLine();
                switch (luachon){
                    case 1:
                        System.out.println("Nhập vào số hội viên muốn thêm: ");
                        int n = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < n; i++) {
                            System.out.println("Nhập hội viên thứ "+(i+1)+".");
                            System.out.print("Nhập mã hội viên: ");
                            String mahv = sc.nextLine();
                            System.out.print("Nhập họ tên hội viên: ");
                            String hoten = sc.nextLine();
                            System.out.print("Nhập số điện thoại: ");
                            String sdt = sc.nextLine();
                            TrangThaiHoiVien tt = TrangThaiHoiVien.HOAT_DONG;
                            HoiVien hv = new HoiVien(mahv,hoten,sdt,tt);
                            if (ht.addHV(hv)){
                                System.out.println("Thêm hội viên thành công !");
                            }else {
                                System.out.println("=> LỖI: Lỗi khi thêm hội viên !!!");
                            }
                            System.out.println();
                        }
                        break;
                    case 2:
                        System.out.print("Nhập mã hội viên muốn xóa: ");
                        String mahv = sc.nextLine().trim();
                        if (ht.deleteHV(mahv)){
                            System.out.println("Xóa hội viên thành công !!!");
                        }else {
                            System.out.println("Xóa không thành công !!!");
                        }
                        break;
                    case 3:
                        System.out.println("-----------LIST HỘI VIÊN --------------");
                        for (HoiVien hv: ht.getallHV()){
                            System.out.println("Mã hội viên: "+hv.getMaHoiVien());
                            System.out.println("Họ tên: "+hv.getHoTen());
                            System.out.println("Số điện thoại: "+hv.getSoDienThoai());
                            System.out.println("Tổng tiền đã đóng: "+hv.getTongTienDaDong());
                            System.out.println("Trạng thái: "+hv.getTrangThai());
                            System.out.println();
                        }
                        break;
                    case 4:
                        System.out.print("Nhập vào số gói tập thêm: ");
                        int m = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < m; i++) {
                            System.out.println("Nhập vào gói tập thứ "+(i+1)+".");
                            System.out.print("Nhập mã gói tập: ");
                            String magoiTap = sc.nextLine();
                            System.out.print("Nhập tên gói: ");
                            String tenGoi = sc.nextLine();
                            System.out.print("Nhập giá: ");
                            double gia = sc.nextDouble();
                            sc.nextLine();
                            System.out.print("Nhập thời hạn (Tháng): ");
                            int ThoiHanThang = sc.nextInt();
                            sc.nextLine();
                            TrangThaiGoiTap tt = TrangThaiGoiTap.DANG_BAN;
                            GoiTap gt = new GoiTap(magoiTap,tenGoi,gia,ThoiHanThang,tt);
                            if (ht.addGoiT(gt)){
                                System.out.println("Thêm gói tập thành công !!!");
                            }else {
                                System.out.println("=> LỖI: xảy ra lỗi khi thêm gói tập !!!");
                            }
                            System.out.println();
                        }
                        break;
                    case 5:
                        System.out.print("Nhập mã gói tập muốn: ");
                        String magt = sc.nextLine();
                        if (ht.deleteGT(magt)){
                            System.out.println("Xóa thành công !!!");
                        }else {
                            System.out.println("Xóa không thành công !!!");
                        }
                        break;
                    case 6:
                        System.out.println("---------- DANH SÁCH GÓI TẬP ---------");
                        for (GoiTap gt: ht.getAllGt()){
                            System.out.println("Mã gói tập: "+gt.getMaGoi());
                            System.out.println("Tên gói tập: "+gt.getTenGoi());
                            System.out.println("Giá: "+String.format("%,.0f",gt.getGia())+" VNĐ");
                            System.out.println("Thời hạn tháng: "+gt.getThoihanThang());
                            System.out.println("Trạng thái: "+gt.getTrangThai());
                            System.out.println();
                        }
                        break;
                    case 7:
                        System.out.println("Nhập số đăng ký gói: ");
                        int k = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < k; i++) {
                            System.out.println("Nhập đăng ký gói thứ "+(i+1)+".");
                            System.out.print("Nhập mã đăng ký: ");
                            String madkg = sc.nextLine();
                            System.out.print("Nhập mã hội viên: ");
                            String mahvien = sc.nextLine();
                            System.out.print("Nhập mã gói: ");
                            String magoi = sc.nextLine();
                            System.out.print("Ngày đăng ký: ");
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                            String ngayDat = sc.nextLine();
                            LocalDate dateDat = LocalDate.parse(ngayDat,formatter);

                            LocalDate dateHetHan = dateDat.plusMonths(ht.getThoiHanGoiTap(magoi));// Công so thang hạn tập của gói vào thời gian đăng ký gói ra thời gian hết hạn.

                            TrangThaiDangKyGoi tt = TrangThaiDangKyGoi.MOI_TAO;
                            DangKyGoi dkg = new DangKyGoi(madkg,mahvien,magoi,dateDat,dateHetHan,tt);
                            if (ht.addDangKyGoiT(dkg)){
                                System.out.println("Đăng ký thành công !!!");
                            }else {
                                System.out.println("Đã xảy ra lỗi khi Đăng ký gói tập không thành công !!!");
                            }
                        }
                        break;
                    case 8:
                        System.out.print("Nhập mã đăng ký gói muốn xóa: ");
                        String madkg = sc.nextLine();
                        if (ht.deleteDKG(madkg)){
                            System.out.println("Xóa thành công !!!");
                        }else {
                            System.out.println("Xảy ra lỗi khi xóa.");
                        }
                        break;
                    case 9:
                        System.out.print("Nhập mã đăng ký thanh toán: ");
                        String madkdelete = sc.nextLine();
                        if (ht.thanhToanDangKy(madkdelete)){
                            System.out.println("Thanh toán thành công !!!");
                        }else {
                            System.out.println("Thanh toán không thành công !!!");
                        }
                        break;
                    case 10:
                        System.out.print("Nhập mã đăng ký gói muốn hủy: ");
                        String madkHuy = sc.nextLine();
                        if (ht.huyDangKy(madkHuy)){
                            System.out.println("Hủy Đăng ký gói thành công !!!");
                        }else {
                            System.out.println("Xảy ra lỗi !!!");
                        }
                        break;
                    case 11:
                        System.out.println("------------- TOP 3 HÔI VIÊN ĐÓNG TIỀN NHIỀU NHẤT --------------");
                        for (HoiVien hv: ht.top3()){
                            System.out.println("Mã hội viên: "+hv.getMaHoiVien());
                            System.out.println("Họ tên: "+hv.getHoTen());
                            System.out.println("Tổng tiền: "+String.format("%,.0f",hv.getTongTienDaDong())+" VNĐ");
                            System.out.println();
                        }
                        break;
                    case 12:
                        System.out.println("------------- THỐNG KÊ DOANH THU THEO NGÀY -------------");
                        System.out.println("     Ngày            VNĐ  ");
                        for (Map.Entry<LocalDate,Double> map:ht.thongKeDTTheoNgay().entrySet()){
                            System.out.println(map.getKey() +"      "+String.format("%,.0f",map.getValue())+" VNĐ");
                        }
                        break;
                    case 13:
                        System.out.println("------------ GÓI TẬP ĐƯƠNG ĐĂNG KÝ NHIỀU NHẤT --------------");
                        Optional<Map.Entry<String,Long>> kq = ht.GoiTapDKNhieuNhat();
                        if (kq.isPresent()){
                            Map.Entry<String,Long> mapp = kq.get();
                            System.out.println("Mã gói đăng ký nhiều nhất: "+mapp.getKey());
                            System.out.println("Số lượng: "+mapp.getValue());
                        }else {
                            System.out.println("=>LỖI: Không có dữ liệu của gói tập đăng ký nhiều nhất.!!");
                        }
                        break;
                    case 0:
                        System.out.println("Đang thoát chương trình......");
                        break;
                    default:
                        System.out.println("Lựa chọn của bạn không hợp lệ !!!");
                }
            }catch (Exception e){
                sc.nextLine();
                System.out.println("Lựa chọn phải là số !!! "+e.getMessage());
            }
        }while (luachon!=0);
    }
}
