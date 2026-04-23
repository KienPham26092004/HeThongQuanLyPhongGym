package HeThongPhanTichKhoPhim;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        String FILE_PATH = "kho_phim.dat";
        List<Phim> listPhim = loadPhim(FILE_PATH);
        if (listPhim == null) listPhim = new ArrayList<>();
        int luachon;
        do {
            System.out.println("============MENU===========");
            System.out.println("1. Thêm phim.");
            System.out.println("2. Tìm Top 3 bộ phim có rating cao nhất.");
            System.out.println("3. In ra danh sách tên của tất cả các đạo diễn trong kho phim.");
            System.out.println("4. Thống kê theo Thể loại.");
            System.out.println("5. Danh sách phim.");
            System.out.println("6. Phân nhóm phim theo năm sản xuất.");
            System.out.println("0. Thoát.");
            System.out.print("Nhập lựa chọn: ");
            luachon = sc.nextInt();
            sc.nextLine();
            switch (luachon) {
                case 1:
                    System.out.print("Nhập số phim: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < n; i++) {
                        System.out.println("Nhập phim thứ "+(i+1)+".");
                        Phim p = new Phim();
                        p.nhap(sc);
                        listPhim.add(p);
                        System.out.println();
                    }
                    save(FILE_PATH,listPhim);
                    break;
                case 2:
                    System.out.println("--------Top 3 bộ phim có rating cao nhất---------");
                    List<Phim> top3Phim = listPhim.stream().sorted(Comparator.comparing(Phim::getRating).reversed()).limit(3).toList();
                    top3Phim.forEach(System.out::println);
                    break;
                case 3:
                    System.out.println("Danh sách tên của tất cả các đạo diễn trong kho phim");
                    List<String> listdaodien = listPhim.stream().map(Phim::getDaoDien).distinct().toList();
                    listdaodien.forEach(System.out::println);
                    break;
                case 4:
                    System.out.println("Thống kê theo Thể loại.");
                    Map<String,Long> listtheLoai = listPhim.stream().collect(Collectors.groupingBy(Phim::getTheLoai,Collectors.counting()));
                    listtheLoai.forEach((theloai,soluong)-> System.out.println("Thể loại: "+theloai+" -> "+soluong));
                    break;
                case 5:
                    System.out.println("Danh sách phim----");
                    listPhim.forEach(Phim::xuat);
                    break;
                case 6:
                    System.out.println("Phân nhóm phim theo năm sản xất.");
                    Map<Integer,List<Phim>> listPhanNhom = listPhim.stream().collect(Collectors.groupingBy(Phim::getNamSX));
                    listPhanNhom.forEach((nam,dsphim)-> {
                        System.out.println("Năm "+nam+" : ");
                        dsphim.forEach(p-> System.out.print(p.getTenPhim()+" "));
                    });
                    break;
                case 0:
                    System.out.println("Đang thoát chương trình....");
                    break;
                default:
                    System.out.println("Lựa chọn của bạn không hợp lệ !!!");
            }
        }while (luachon!=0);
    }
    public static List<Phim> loadPhim(String FILE_PATH){
        File file = new File(FILE_PATH);
        if (!file.exists()){
            System.out.println("Chưa có dữ liệu cũ, hệ thống bắt đầu mới. ");
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))){
            return (List<Phim>) ois.readObject();
        }catch (IOException | ClassNotFoundException e){
            System.out.println("=> Lỗi load file: "+e.getMessage());
            return new ArrayList<>();
        }
    }
    public static void save(String FILE_PATH, List<Phim> list){
        try (ObjectOutputStream outPut = new ObjectOutputStream(new FileOutputStream(FILE_PATH))){
            outPut.writeObject(list);
            System.out.println("Lưu phim vào file thành công !!!");
        } catch (IOException e) {
            System.out.println("=> LỖI: "+e.getMessage());
        }
    }
}

