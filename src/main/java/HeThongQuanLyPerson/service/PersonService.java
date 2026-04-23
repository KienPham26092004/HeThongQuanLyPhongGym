package HeThongQuanLyPerson.service;

import HeThongQuanLyPerson.model.Person;
import HeThongQuanLyPerson.respository.PersonRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class PersonService {
    private final PersonRepository ps;

    public PersonService(PersonRepository ps) {
        this.ps = ps;
    }
    public boolean addPerson(Person p){
        return ps.save(p);
    }
    public boolean deletePerson(String id){
        return ps.delete(id);
    }
    public List<Person> getAllPerson(){
        return ps.getAll();
    }
    public Optional<Person> findId(String id){
        return ps.findById(id);
    }
    public Optional<Person> nguoiTNMax(){
        return ps.getAll().stream().max(Comparator.comparing(Person::tinhThuNhap));
    }
    public List<Person> top3ThuNhap(){
        return ps.getAll().stream().sorted(Comparator.comparing(Person::tinhThuNhap).reversed())
                .limit(3)
                .collect(Collectors.toList());
    }
    public double thuNhapTrungBinh(){
        return ps.getAll().stream().mapToDouble(Person::tinhThuNhap).average().getAsDouble();
    }
    public boolean coNguoiThuNhapThap(double muc){
        return ps.getAll().stream().anyMatch(p -> p.tinhThuNhap() < muc);
    }
    public Map<String, List<Person>> nhomTheoThuNhap(){
        return ps.getAll().stream().collect(Collectors.groupingBy(person -> {
            double thunhap = person.tinhThuNhap();
            if (thunhap < 5000000){
                return "Thấp";
            } else if (thunhap > 5000000 && thunhap <= 15000000) {
                return "Trung bình";
            }else {
                return "cao";
            }
        }));
    }
    public List<Person> xoaNguoiThuNhapThap(double muc){
        return ps.getAll().stream().dropWhile(person -> person.tinhThuNhap() < muc).toList();
    }
}
