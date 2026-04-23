package CoffeeShopManager.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    @FXML
    private Button btnTongQuan;
    @FXML
    private Button btnNhanVien;
    @FXML
    private Button btnSanPham;
    @FXML
    private Button btnDanhMuc;
    @FXML
    private Button btnHoaDon;
    @FXML
    private Button btnDangXuat;
    @FXML
    private VBox dashboardView;
    @FXML
    private AnchorPane homeForm;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
    @FXML
    public void switchForm(ActionEvent event){
        Button btn = (Button) event.getSource();
        dashboardView.setVisible(false);

        if (btn == btnTongQuan){
            homeForm.getChildren().removeIf(node -> node != dashboardView);
            dashboardView.setVisible(true);
        }
        else if (btn == btnSanPham){
            loadChillForm("/CoffeeShopManager/SanPhamView.fxml");
        }
    }
    public void loadChillForm(String fxmlPath){
        try {
            homeForm.getChildren().removeIf(node -> node != dashboardView);
            FXMLLoader loader =new FXMLLoader(getClass().getResource(fxmlPath));
            Node node = loader.load();

            AnchorPane.setTopAnchor(node, 0.0);
            AnchorPane.setBottomAnchor(node, 0.0);
            AnchorPane.setLeftAnchor(node, 0.0);
            AnchorPane.setRightAnchor(node, 0.0);
            homeForm.getChildren().add(node);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Lỗi", "Không thể mở form: "+ fxmlPath + "\n"+ e.getMessage());
        }
    }
    public void showAlert(String title, String content){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    @FXML
    public void logout(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Xác nhận");
        alert.setHeaderText("Bạn có muốn đăng xuất");
        Optional<ButtonType> result =alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK){
            try {
                btnDangXuat.getScene().getWindow().hide();
                Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/CoffeeShopManager/LoginView.fxml")));
                Stage stage =new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("ĐĂNG NHẬP HỆ THỐNG");
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
