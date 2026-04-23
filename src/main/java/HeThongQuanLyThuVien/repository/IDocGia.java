package HeThongQuanLyThuVien.repository;

import HeThongQuanLyThuVien.model.DocGia;
import HeThongQuanLyThuVien.model.Sach;

import java.util.List;

public interface IDocGia {
    boolean addDocGia(DocGia dg);
    boolean deleteDocGia(String id);
    List<DocGia> getAllDocGia();
    boolean KtraDocGia(String id);
}
