package QuanLySinhVien;

import java.util.Scanner;

public class Main {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        ThucHienSV thsv = new ThucHienSV();
        int luachon = 0;
        do {
            System.out.println("=========MENU==========");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Tìm kiếm sinh vieen");
            System.out.println("3. Cập nhật điểm sinh veen");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Hiển thị sinh viên có điểm cao nhất");
            System.out.println("6. Hiển thị ds sinh viên");
            System.out.println("7. Hiển thị danh sách sinh vieenm có điểm max");
            System.out.println("0. Thoát chương trình");
            System.out.print("Nhập lựa chọn: ");
            try {
                luachon = sc.nextInt();
                sc.nextLine();
                switch (luachon){
                    case 1:
                        System.out.println("Nhập số sinh viên muốn thêm: ");
                        int n = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < n; i++) {
                            System.out.println("Nhập sinh viên thứ "+(i+1)+" : ");
                            thsv.nhap();
                            System.out.println();
                        }
                        break;
                    case 2:
                        thsv.timSV();
                        break;
                    case 3:
                        thsv.update();
                        break;
                    case 4:
                        thsv.deleteSV();
                        break;
                    case 5:
                        thsv.svmax();
                        break;
                    case 6:
                        thsv.hienThi();
                        break;
                    case 7:
                        thsv.listdsmax();
                        break;
                    case 0:
                        System.out.println("Đang thoát chương trình.....");
                        break;
                }
            }catch (Exception e){
                e.printStackTrace();
                System.out.println("Lựa chọn phải là số !!!");
            }
        }while (luachon != 0);
    }
}
