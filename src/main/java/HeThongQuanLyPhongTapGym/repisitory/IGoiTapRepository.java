package HeThongQuanLyPhongTapGym.repisitory;

import HeThongQuanLyPhongTapGym.model.GoiTap;

import java.util.List;
import java.util.Optional;

public interface IGoiTapRepository {
    boolean addGoiTap(GoiTap gt);
    boolean deleteGoiTap(String id);
    List<GoiTap> getAllGoiTap();
    Optional<GoiTap> findByIdGoiTap(String maGT);
}
