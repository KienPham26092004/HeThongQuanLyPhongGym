package CoffeeShopManager.controller;

import CoffeeShopManager.database.NhanVienDAO;
import CoffeeShopManager.model.NhanVien;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;

public class LoginController {
    @FXML
    private TextField txtUser;
    @FXML
    private PasswordField txtPass;

    public void handleLogin(){
        String user = txtUser.getText();
        String pass = txtPass.getText();

        if (user.isEmpty()){
            JOptionPane.showMessageDialog(
                    null,
                    "Vui lòng nhập tài khoản !",
                    "Cảnh báo",
                    JOptionPane.WARNING_MESSAGE
            );
        }
        if (pass.isEmpty()){
            JOptionPane.showMessageDialog(
                    null,
                    "Vui lòng nhập mật khẩu !",
                    "Cảnh báo",
                    JOptionPane.WARNING_MESSAGE
            );
        }
        // gọi dao kiểm tra database
        NhanVienDAO dao = new NhanVienDAO();
        NhanVien nv = dao.checkLogin(user,pass);
        if (nv != null){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Thành công !");
            alert.setHeaderText(null);
            alert.setContentText("Xin chào: "+nv.getHoTen() +" ("+nv.getChucVu()+")");
            alert.showAndWait();
            try {
                // Đóng cửa sổ hiện tại !
                Stage currentStage = (Stage) txtUser.getScene().getWindow();
                currentStage.close();

                // load giao diện main
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/CoffeeShopManager/MainView.fxml"));
                Parent root = loader.load();

                //Tạo cửa sổ Mới
                Stage newStage = new Stage();
                newStage.setTitle("Hệ thống quản lý Cofee of tea !");
                newStage.setScene(new Scene(root));
                newStage.show();
            }catch (Exception e){
                e.printStackTrace();
                System.err.println("Lỗi khi mở màn hình chính !");
            }
        }else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Lỗi");
            alert.setHeaderText(null);
            alert.setContentText("Tài khoản hoặc mật khẩu không chính xác !!!");
            alert.showAndWait();
        }
    }
}
