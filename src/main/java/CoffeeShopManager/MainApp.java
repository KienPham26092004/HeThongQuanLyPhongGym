package CoffeeShopManager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/CoffeeShopManager/LoginView.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root,550,400);
            primaryStage.setTitle("Hệ thống quản lý Cafe");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Lỗi load FXML: Kiểm tra lại đường dẫn file Login.fxml!");
        }
    }

    public static void main(String [] args){
        launch(args);
    }
}
