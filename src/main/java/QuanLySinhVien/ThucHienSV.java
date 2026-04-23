package QuanLySinhVien;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.*;

@AllArgsConstructor
public class ThucHienSV {
    private List<SinhVien> listSV;
    private Map<String,SinhVien> svMap;
    public ThucHienSV(){
        this.listSV = new ArrayList<>();
        this.svMap = new HashMap<>();
    }

    public void hienThi() {
        List<SinhVien> dssv = listSV.stream().sorted(Comparator.comparing(SinhVien::getDiemTB).reversed()).toList();
        for (SinhVien sv: dssv){
            xuat(sv);
            System.out.println();
        }
    }

    public void timSV() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sinh viên cần tìm: ");
        String masvSearch = sc.nextLine();
        boolean ktraSearch = false;
        for (SinhVien sv: listSV){
            if (sv.getId().equals(masvSearch)){
                xuat(sv);
                ktraSearch = true;
                System.out.println("Tìm thấy sinh viên !!!");
            }
        }
        if (!ktraSearch){
            System.out.println("Không tìm thấy sinh viên !!!");
        }
    }

    public void update() {
        boolean svupdate = false;
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sinh viên: ");
        String masvUpdate = sc.nextLine();
        for (SinhVien sv:listSV){
            if (sv.getId().equals(masvUpdate)){
                svupdate = true;
                System.out.print("Nhập điểm cập nhật: ");
                sv.setDiemTB(sc.nextDouble());
                sc.nextLine();
            }
        }
        if (svupdate){
            System.out.println("Cập nhật điểm thành công !");
        }else {
            System.out.println("Không tìm thấy sinh viên với mã sv là: "+masvUpdate +" !!!");
        }
    }

    public void deleteSV() {
        Scanner sc = new Scanner(System.in);
        boolean deletesv = false;
        System.out.print("Nhập mã sinh viên xóa: ");
        String masvXoa = sc.nextLine();
        for (SinhVien sv:listSV){
            if (sv.getId().equals(masvXoa)){
                deletesv = true;
                listSV.remove(sv);
                System.out.println("Tìm thấy sinh viên !");
            }
        }
        if (deletesv){
            System.out.println("Xóa sinh viên thành công!");
        }else {
            System.out.println("Không tìm thấy sinh viên !");
        }
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sinh viên: ");
        String masv = sc.nextLine();
        System.out.print("Nhập họ tên: ");
        String hoTen = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        int tuoi = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhập điểm trung bình: ");
        double diemTb = sc.nextDouble();
        sc.nextLine();
       if (svMap.containsKey(masv)){
           System.out.println("Sinh viên đã tồn tại !!!");
       }
        SinhVien sv = new SinhVien(masv,hoTen,tuoi,diemTb);
        listSV.add(sv);
        svMap.put(masv,sv);
    }

    public void xuat(SinhVien sv){
        System.out.println("Mã sinh viên: "+ sv.getId());
        System.out.println("Họ tên: "+sv.getHoTen());
        System.out.println("Tuổi: "+sv.getTuoi());
        System.out.println("Điểm trung bình: "+sv.getDiemTB());
    }
    public void svmax(){
        List<SinhVien> listmax = listSV.stream().max(Comparator.comparing(SinhVien::getDiemTB)).stream().toList();
        for (SinhVien sv: listmax){
            xuat(sv);
        }
    }
    public void listdsmax(){
        double max = Double.MIN_VALUE;
        List<SinhVien> dsmax = new ArrayList<>();
        for (SinhVien sv: svMap.values()){
            if (sv.getDiemTB() > max){
                max = sv.getDiemTB();
                dsmax.clear();
                dsmax.add(sv);
            } else if (sv.getDiemTB() == max) {
                dsmax.add(sv);
            }
        }
        dsmax.stream().forEach(this::xuat);
    }
}
