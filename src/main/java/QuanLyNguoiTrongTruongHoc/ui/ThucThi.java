package QuanLyNguoiTrongTruongHoc.ui;

import QuanLyNguoiTrongTruongHoc.service.PersonService;
import QuanLyNguoiTrongTruongHoc.model.GiangVien;
import QuanLyNguoiTrongTruongHoc.model.Person;
import QuanLyNguoiTrongTruongHoc.model.SinhVien;
import lombok.NoArgsConstructor;

import java.util.*;
@NoArgsConstructor
public class ThucThi {
    PersonService ps = new PersonService();
    private  final  Scanner sc = new Scanner(System.in);
    public void menu(){
        int luachon = 0;
        String chon = "";
        do {
            System.out.println("=================MENU==================");
            System.out.println("1. Thêm sinh viên và giảng viên");
            System.out.println("2. In tất cả thông tin.");
            System.out.println("3. In người có thu nhập cao nhât!");
            System.out.println("4. In tất cả người có thu nhập cao nhất (nếu bằng nhau)");
            System.out.println("5. In ds doanh thu giảm dần.");
            System.out.println("0. Thoát chương trình....");
            System.out.print("Nhập lựa chọn: ");
            try {
                luachon = sc.nextInt();
                sc.nextLine();
                switch (luachon){
                    case 1:
                        do {
                            System.out.println("a. Thêm sinh viên");
                            System.out.println("b. Thêm giảng viên");
                            System.out.println("Nhập c để quay lại.");
                            System.out.print("Chọn: ");
                            try {
                                chon = sc.nextLine().trim().toLowerCase();
                                switch (chon){
                                    case "a":
                                        System.out.print("Nhập vào số sinh viên muốn thêm: ");
                                        int n = sc.nextInt();
                                        sc.nextLine();
                                        for (int i = 0; i < n; i++) {
                                            System.out.println("Nhập vào sinh viên thứ "+(i+1)+".");
                                            Person p = new SinhVien();
                                            p.nhap();
                                            if (ps.addPerson(p)){
                                                System.out.println("Thêm sinh viên thứ "+(i+1)+" thành công!");
                                            }else {
                                                System.out.println("Sinh viên này đã tồn tại trong hệ thống!!!");
                                            }
                                            System.out.println();
                                        }
                                        break;
                                    case "b":
                                        System.out.print("Nhập vào số giảng viên muốn thêm: ");
                                        int m = sc.nextInt();
                                        sc.nextLine();
                                        for (int i = 0; i < m; i++) {
                                            System.out.println("Nhập vào giảng viên thứ " + (i + 1) + ".");
                                            Person p = new GiangVien();
                                            p.nhap();
                                            if (ps.addPerson(p)){
                                                System.out.println("Thêm giảng viên thứ "+(i+1) +" thành công!");
                                            }else {
                                                System.out.println("Giảng viên này đã tồn tại trong hệ thống!!!");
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
                        List<Person> personList = ps.getAllPerson();
                        for (Person p: personList){
                            p.xuat();
                            System.out.println();
                        }
                        break;
                    case 3:
                        System.out.println("----- Người có thu nhập max ------");
                        ps.nguoiTNMax().ifPresentOrElse(
                                Person::xuat,// nếu có giá trị thì chạy dòng này
                                () -> System.out.println("Danh sách trống!")
                        );
                        break;
                    case 4:
                        System.out.println("--------- DANH SÁCH TẤT CẢ NHỮNG NGƯỜI CÓ THU NHẬP CAO NHẤT ----------");
                        List<Person> listMax = ps.dsThuNhapMax();
                        listMax.forEach(Person::xuat);
                        break;
                    case 5:
                        System.out.println("-------- DANH SÁCH DOANH THU GIẢM DẦN ---------");
                        ps.dsThuNhapGiamDan().forEach(Person::xuat);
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
