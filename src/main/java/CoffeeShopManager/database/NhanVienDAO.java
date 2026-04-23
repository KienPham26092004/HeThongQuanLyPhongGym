package CoffeeShopManager.database;

import CoffeeShopManager.model.NhanVien;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class NhanVienDAO {
    public NhanVien checkLogin(String user, String pass){
        NhanVien nv = null;
        String sql = "SELECT * FROM nhan_vien WHERE username = ? AND password = ?";
        try {
            Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            // Gán dữ liệu vào dấu ? (An toàn tuyệt đối)
            ps.setString(1,user);
            ps.setString(2,pass);

            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                nv = new NhanVien();
                nv.setId(rs.getInt("id"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setUsername(rs.getString("username"));
                nv.setChucVu(rs.getString("chuc_vu"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return nv;
    }
}
