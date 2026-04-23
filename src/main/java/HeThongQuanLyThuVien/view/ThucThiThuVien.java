package HeThongQuanLyThuVien.view;

import HeThongQuanLyThuVien.model.*;
import HeThongQuanLyThuVien.repository.*;
import HeThongQuanLyThuVien.service.ThuVienService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ThucThiThuVien {
    private final Scanner sc = new Scanner(System.in);
    public void menu(){
        ISach sach = new SachRepositoryImpl();
        IDocGia dg = new DocGiaRepository();
        IPhieuMuon pm = new PhieuMuonRepository(sach,dg);
        ThuVienService tvService = new ThuVienService(sach,dg,pm);
        int luachon = 0;
        do {
            System.out.println("======================== MENU =======================");
            System.out.println("1. Thêm sách.");
            System.out.println("2. Xóa sách.");
            System.out.println("3. Hiển thị sách.");
            System.out.println("4. Sắp xếp sách theo giá trị tăng dần.");
            System.out.println("5. Tìm sách còn hàng.");
            System.out.println("6. Thêm độc giả.");
            System.out.println("7. Xóa độc giả.");
            System.out.println("8. Hiển thị độc giả.");
            System.out.println("9. Mượn sách.");
            System.out.println("10. Trả sách.");
            System.out.println("11. Hiển thị phiếu mượn.");
            System.out.println("12. Thống kê tiền phạt của tất cả độc giả.");
            System.out.println("13. Danh sách sách đang được mượn.");
            System.out.println("14. Top 3 độc giả mượn nhiều nhất.");
            System.out.println("0. Thoát chương trình.....");
            System.out.print("Nhập lựa chọn: ");
            try {
                luachon = sc.nextInt();
                sc.nextLine();
                switch (luachon){
                    case 1:
                        System.out.println("a. Thêm sách giáo khoa.");
                        System.out.println("b. Thêm sách tham khảo.");
                        System.out.print("Chọn: ");
                        try {
                            String chon = sc.nextLine().trim().toLowerCase();
                            switch (chon) {
                                case "a":
                                    System.out.print("Nhập số lượng sách giáo khoa muốn thêm: ");
                                    int n = sc.nextInt();
                                    sc.nextLine();
                                    for (int i = 0; i < n; i++) {
                                        System.out.println("Nhập vao sách giáo khoa thứ "+(i+1)+".");
                                        Sach s = new SachGiaoKhoa();
                                        s.nhap();
                                        tvService.addBooks(s);
                                        System.out.println();
                                    }
                                    break;
                                case "b":
                                    System.out.print("Nhập số lượng sách tham khảo muốn thêm: ");
                                    int m = sc.nextInt();
                                    sc.nextLine();
                                    for (int i = 0; i < m; i++) {
                                        System.out.println("Nhập vao sách tham khảo thứ "+(i+1)+".");
                                        Sach s = new SachThamKhao();
                                        s.nhap();
                                        tvService.addBooks(s);
                                        System.out.println();
                                    }
                                    break;
                                default:
                                    System.out.println("Lựa chọn không đúng!!!");
                            }
                        } catch (Exception e) {
                            System.out.println("Lựa chọn phải là các chữ cái 'a,b,c,....'!!!");
                            sc.nextLine();
                        }
                        break;
                    case 2:
                        System.out.println("Nhập mã sách muốn xóa: ");
                        String id = sc.nextLine().trim();
                        if (tvService.deleteBooks(id)){
                            System.out.println("Xóa sách thành công !!!");
                        }else {
                            System.out.println("=> LỖI: Sách không tồn tại trong hệ thống hoặc xảy ra lỗi khi xóa sách!!!");
                        }
                        break;
                    case 3:
                        System.out.println("----------------- LIST BOOKS -----------------");
                        List<Sach> sachList = tvService.getAllbook();
                        for (Sach s: sachList){
                            s.xuat();
                            System.out.println();
                        }
                        break;
                    case 4:
                        System.out.println("-------------- LIST SAU KHI SORT TĂNG DẦN --------------");
                        List<Sach> listSort = tvService.sortedBook();
                        for (Sach s: listSort){
                            s.xuat();
                            System.out.println();
                        }
                        break;
                    case 5:
                        System.out.print("Nhập mã sách tìm(Check): ");
                        String idSearch = sc.nextLine();
                        tvService.findIDBookConHang(idSearch).ifPresent(Sach::xuat);
                        break;
                    case 6:
                        System.out.print("Nhập vào số lượng độc giả muốn thêm: ");
                        int soluongdg = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < soluongdg; i++) {
                            System.out.println("Nhập vào độc giả thứ "+(i+1)+".");
                            DocGia dgia = new DocGia();
                            dgia.nhap();
                            tvService.addReader(dgia);
                            System.out.println();
                        }
                        break;
                    case 7:
                        System.out.print("Nhập mã độc giả muốn xóa: ");
                        String docgia = sc.nextLine().trim();
                        if (tvService.deleteReader(docgia)){
                            System.out.println("Xóa thành công !!!");
                        }else {
                            System.out.println("Xóa độc giả không thành công !!!");
                        }
                        break;
                    case 8:
                        System.out.println("--------------- DANH SÁCH ĐỘC GIẢ ---------------");
                        List<DocGia> listdg = tvService.getAllReader();
                        for (DocGia d: listdg){
                            d.xuat();
                            System.out.println();
                        }
                        break;
                    case 9:
                        PhieuMuon phieumuon = new PhieuMuon();
                        phieumuon.nhap();
                        if (tvService.muonBook(phieumuon)){
                            System.out.println("Thêm phiếu mượn thành công !!!");
                        }else {
                            System.out.println("=> LỖI: Thêm phiếu thất bại do phiếu đã tồn tại hoặc mã độc giả và mã sách không tồn tại trong hệ thống !!!");
                        }
                        break;
                    case 10:
                        System.out.print("Nhập mã phiếu: ");
                        String maphieu = sc.nextLine();
                        System.out.print("Nhập ngày trả(dd/MM/yyyy): ");
                        LocalDate dateTra;
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        String ngaytra = sc.nextLine().trim();
                        dateTra = LocalDate.parse(ngaytra,formatter);
                        if (tvService.traSach(maphieu,dateTra)){
                            System.out.println("Trả sách thành công !!!");
                        }else {
                            System.out.println("=> LỖI: Mã phiếu không tồn tại trong hệ thông !!!");
                        }
                        break;
                    case 11:
                        System.out.println("----------- LIST PHIẾU MƯỢN -----------");
                        List<PhieuMuon> phieuMuons = pm.getAllPhieuMuon();
                        for (PhieuMuon phieuMuon: phieuMuons){
                            phieuMuon.xuat();
                            System.out.println();
                        }
                        break;
                    case 12:
                        System.out.println("Tổng tiền phạt của tất cả độc giả: "+String.format("%,.0f",tvService.tongTienPhatAllReader())+" VNĐ");
                        break;
                    case 13:
                        System.out.println("------------------ DAANH SÁCH SÁCH ĐANG ĐƯỢC MƯỢN -------------------");
                        List<String> sachMuon = tvService.sachDangDuocMuon();
                        for (String s: sachMuon){
                            System.out.println(s+" ");
                        }
                        break;
                    case 14:
                        System.out.println("-------- TOP 3 ĐỘC GIẢ MƯỢN NHIỀU NHẤT ---------");
                        Map<String,Integer> maptop3 = tvService.top3docGia();
                        for (Map.Entry<String,Integer> map : maptop3.entrySet()){
                            System.out.println("Mã đọc giả: "+map.getKey()+" mượn "+map.getValue()+" quyển sách.");
                        }
                        break;
                    case 0:
                        System.out.println("Đang thoát chương trình.....");
                        break;
                    default:
                        System.out.println("Lựa chọn của bạn không hợp lệ !!!");
                }
            }catch (Exception e){
                System.out.println("Lựa chọn phải là số !!! "+e.getMessage());
                sc.nextLine();
            }
        }while (luachon != 0);
    }
}
