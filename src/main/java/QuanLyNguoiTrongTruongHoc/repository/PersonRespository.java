package QuanLyNguoiTrongTruongHoc.repository;
import QuanLyNguoiTrongTruongHoc.model.Person;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public interface PersonRespository {
    boolean save(Person p);
    List<Person> getAll();
    Optional<Person> findById(String id);
    boolean delete(String id);
}
