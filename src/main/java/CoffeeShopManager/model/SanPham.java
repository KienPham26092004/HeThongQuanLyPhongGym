package CoffeeShopManager.model;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SanPham {
    private int id;
    private String tenMon;
    private double gia;
    private int danhMucId;
}
