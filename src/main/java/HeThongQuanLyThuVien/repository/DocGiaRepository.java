package HeThongQuanLyThuVien.repository;

import HeThongQuanLyThuVien.model.DocGia;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DocGiaRepository implements IDocGia{
    private final Map<String,DocGia> mapDocGia;

    public DocGiaRepository(){
        this.mapDocGia = new HashMap<>();
    }
    @Override
    public boolean addDocGia(DocGia dg) {
        if (mapDocGia.containsKey(dg.getMaDocGia())){
            return false;
        }
        mapDocGia.put(dg.getMaDocGia(),dg);
        return true;
    }

    @Override
    public boolean deleteDocGia(String id) {
        if (mapDocGia.containsKey(id)){
            mapDocGia.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public List<DocGia> getAllDocGia() {
        return new ArrayList<>(mapDocGia.values());
    }

    @Override
    public boolean KtraDocGia(String id) {
        return mapDocGia.containsKey(id);
    }
}
