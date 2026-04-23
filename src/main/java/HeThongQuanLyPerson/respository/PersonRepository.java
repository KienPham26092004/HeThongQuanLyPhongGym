package HeThongQuanLyPerson.respository;

import HeThongQuanLyPerson.model.Person;

import java.util.List;
import java.util.Optional;

public interface PersonRepository {
    boolean save(Person p);
    Optional<Person> findById(String id);
    boolean delete(String id);
    List<Person> getAll();
}
