package QuanLyNguoiTrongTruongHoc.repository;

import QuanLyNguoiTrongTruongHoc.model.Person;

import java.util.*;

public class PersonRepositoryImpl implements PersonRespository{
    private Map<String,Person> mapds;
    public PersonRepositoryImpl(){
        this.mapds = new HashMap<>();
    }
    @Override
    public boolean save(Person p) {
        if (mapds.containsKey(p.getMa())){
            return false;
        }
        mapds.put(p.getMa(),p);
        return true;
    }

    @Override
    public List<Person> getAll() {
        return new ArrayList<>(mapds.values());
    }

    @Override
    public Optional<Person> findById(String id) {
        return Optional.ofNullable(mapds.get(id));
    }

    @Override
    public boolean delete(String id) {
        if (mapds.containsKey(id)){
            mapds.remove(id);
            return true;
        }
        return false;
    }
}
