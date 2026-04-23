package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class AppJavaFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // ĐOẠN NÀY QUAN TRỌNG NHẤT:
        // Nó sẽ đi tìm file "GiaoDienChinh.fxml" nằm cùng chỗ với file này để tải lên
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("GiaoDienChinh.fxml")));

        // Tạo Scene từ giao diện đã load
        Scene scene = new Scene(root);

        // Cài đặt tiêu đề
        stage.setTitle("Quản Lý Đơn Hàng");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}