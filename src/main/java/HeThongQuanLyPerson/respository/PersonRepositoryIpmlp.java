package HeThongQuanLyPerson.respository;

import HeThongQuanLyPerson.model.Person;

import java.util.*;

public class PersonRepositoryIpmlp implements PersonRepository{
    private Map<String, Person> mapds;

    public PersonRepositoryIpmlp(){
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
    public Optional<Person> findById(String id) {
        return Optional.ofNullable(mapds.get(id));
    }

    @Override
    public boolean delete(String id) {
        if(mapds.containsKey(id)){
            mapds.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Person> getAll() {
        return new ArrayList<>(mapds.values());
    }
}
