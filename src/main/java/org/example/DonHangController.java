package org.example;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class DonHangController {
    @FXML
    private TextField txtTen;

    @FXML
    public void bamNutLuu() {
        System.out.println("Đã bấm nút! Tên khách: " + txtTen.getText());
    }
}
