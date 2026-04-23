package HeThongQuanLyPerson.view;

import HeThongQuanLyPerson.model.NhanVienChinhThuc;
import HeThongQuanLyPerson.model.NhanVienThoiVu;
import HeThongQuanLyPerson.model.Person;
import HeThongQuanLyPerson.respository.PersonRepository;
import HeThongQuanLyPerson.respository.PersonRepositoryIpmlp;
import HeThongQuanLyPerson.service.PersonService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ThucThiPerson {
    PersonRepository pson = new PersonRepositoryIpmlp();
    PersonService ps = new PersonService(pson);
    private  final Scanner sc = new Scanner(System.in);
    public void menu(){
        int luachon = 0;
        String chon = "";
        do {
            System.out.println("=================MENU==================");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. In tất cả thông tin.");
            System.out.println("3. Xóa nhân viên");
            System.out.println("4. Lấy 3 người có doanh thu cao nhất theo chiều giảm dần.");
            System.out.println("5. Tinh Thu nhập trung bình của nhân viên.");
            System.out.println("6. Kiểm tra xem có người có thu nhập dưới múc X không?");
            System.out.println("7. Nhóm nhân viên theo thu nhập(< 5 củ - Thấp, 5-15 củ - Trung bình, >= 15 củ - Cao");
            System.out.println("8. Xóa tất cả nhân viên có thu nhập < X");
            System.out.println("9. Tìm nhân viên.");
            System.out.println("0. Thoát chương trình....");
            System.out.print("Nhập lựa chọn: ");
            try {
                luachon = sc.nextInt();
                sc.nextLine();
                switch (luachon){
                    case 1:
                        do {
                            System.out.println("a. Thêm nhân viên chính thức");
                            System.out.println("b. Thêm nhân viên thời vụ");
                            System.out.println("Nhập c để quay lại.");
                            System.out.print("Chọn: ");
                            try {
                                chon = sc.nextLine().trim().toLowerCase();
                                switch (chon){
                                    case "a":
                                        System.out.print("Nhập vào số nhân viên chính thức muốn thêm: ");
                                        int n = sc.nextInt();
                                        sc.nextLine();
                                        for (int i = 0; i < n; i++) {
                                            System.out.println("Nhập vào nhân viên thứ "+(i+1)+".");
                                            HeThongQuanLyPerson.model.Person p = new NhanVienChinhThuc();
                                            p.nhap();
                                            if (ps.addPerson(p)){
                                                System.out.println("Thêm nhân viên thứ "+(i+1)+" thành công!");
                                            }else {
                                                System.out.println("Nhân viên này đã tồn tại trong hệ thống!!!");
                                            }
                                            System.out.println();
                                        }
                                        break;
                                    case "b":
                                        System.out.print("Nhập vào số nhân viên thời vụ muốn thêm: ");
                                        int m = sc.nextInt();
                                        sc.nextLine();
                                        for (int i = 0; i < m; i++) {
                                            System.out.println("Nhập vào nhân viên thứ " + (i + 1) + ".");
                                            HeThongQuanLyPerson.model.Person person = new NhanVienThoiVu();
                                            person.nhap();
                                            if (ps.addPerson(person)){
                                                System.out.println("Thêm nhân viên viên thứ "+(i+1) +" thành công!");
                                            }else {
                                                System.out.println("Nhân viên viên này đã tồn tại trong hệ thống!!!");
                                            }
                                            System.out.println();
                                        }
                                        break;
                                    case "c":
                                        System.out.println("Đang quay lại menu chính.");
                                        break;
                                    default:
                                        System.out.println("Lựa chọn của bạn khng hợp lệ !!!");
                                }
                            }catch (Exception e){
                                System.out.println("Lựa chọn không hợp lệ lựa chọn phải là 'a,b,c' != số."+e.getMessage());
                                sc.nextLine();
                            }
                        }while (!chon.equals("c"));
                        break;
                    case 2:
                        System.out.println("--------- THÔNG TIN ---------");
                        List<HeThongQuanLyPerson.model.Person> personList = ps.getAllPerson();
                        if (personList.isEmpty()){
                            System.out.println("Danh sách trống");
                        }else {
                            for (HeThongQuanLyPerson.model.Person p : personList) {
                                p.xuat();
                                System.out.println();
                            }
                        }
                        break;
                    case 3:
                        System.out.print("Nhập mã nhân viên xóa: ");
                        String id  = sc.nextLine().trim();
                        if (ps.deletePerson(id)){
                            System.out.println("Xóa nhân viên thành công!");
                        }else {
                            System.out.println("Xóa nhân viên khong thành công !!!");
                        }
                        break;
                    case 4:
                        System.out.println("--------- DANH SÁCH 3 NGƯỜI CÓ THU NHẬP CAO NHẤT theo chiều giảm dần ----------");
                        List<HeThongQuanLyPerson.model.Person> listtop3 = ps.top3ThuNhap();
                        for (HeThongQuanLyPerson.model.Person p: listtop3){
                            p.xuat();
                            System.out.println();
                        }
                        break;
                    case 5:
                        System.out.println("-------- Thu nhập trung bình của nhân viên ---------");
                        System.out.println("Thu nhập trung bình: "+String.format("%,.0f",ps.thuNhapTrungBinh()));
                        break;
                    case 6:
                        System.out.print("Nhập vào mức: ");
                        double muc = sc.nextDouble();
                        sc.nextLine();
                        if (ps.coNguoiThuNhapThap(muc)){
                            System.out.println("Có tồn tại người thu nhập dưới mức "+String.format("%,.0f",muc));
                        }else {
                            System.out.println("Không tồn tại người thu nhập dưới mức "+String.format("%,.0f",muc));
                        }
                        break;
                    case 7:
                        System.out.println("-------- NHÓM NHÂN VIÊN THEO THU NHẬP --------");
                        Map<String,List<Person>> dsThuNhap = ps.nhomTheoThuNhap();
                        for (Map.Entry<String,List<Person>> mp: dsThuNhap.entrySet()){
                            System.out.println("---- Nhân viên doanh thu "+mp.getKey() + " ------");
                            for (Person p : mp.getValue()){
                                p.xuat();
                                System.out.println();
                            }
                        }
                        break;
                    case 8:
                        System.out.print("Nhập mức: ");
                        double mucc = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("--------- DANH SÁCH SAU KHI XÓA TẤT CẢ NHÂN VIEN CÓ THU NHẬP < "+String.format("%,.0f",mucc)+" ----------");
                        List<Person> dsXoaNVTheoMuc = ps.xoaNguoiThuNhapThap(mucc);
                        for (Person p: dsXoaNVTheoMuc){
                            p.xuat();
                            System.out.println();
                        }
                        break;
                    case 9:
                        System.out.print("Nhập mã nhân viên cần tìm: ");
                        String idsearch = sc.nextLine();
                        ps.findId(idsearch).ifPresentOrElse(Person::xuat,
                                () -> System.out.println("Không tìm thấy nhân viên với mã "+idsearch));
                        break;
                    case 10:
                        System.out.println("----- Ngời thu nhập lớn nhất ------");
                        ps.nguoiTNMax().ifPresentOrElse(Person::xuat,
                                () -> System.out.println("Danh sách rỗng!")
                                );
                        break;
                    case 0:
                        System.out.println("Đang thoát chương tình....");
                        break;
                    default:
                        System.out.println("Lựa chọn của bạn không hợp lệ !!!");
                }
            }catch (Exception e){
                System.out.println("Lựa chọn phải nhập so !!! "+e.getMessage());
                sc.nextLine();
            }
        }while (luachon != 0);
    }
}
