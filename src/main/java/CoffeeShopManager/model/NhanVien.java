package CoffeeShopManager.model;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NhanVien {
    private int id;
    private String hoTen;
    private String username;
    private String password;
    private String chucVu; // "ADMIN" hoặc "STAFF"
}
