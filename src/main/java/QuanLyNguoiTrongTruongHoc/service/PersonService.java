package QuanLyNguoiTrongTruongHoc.service;

import QuanLyNguoiTrongTruongHoc.model.Person;
import QuanLyNguoiTrongTruongHoc.repository.PersonRepositoryImpl;
import QuanLyNguoiTrongTruongHoc.repository.PersonRespository;

import java.util.*;

public class PersonService {
    private PersonRespository ps;
    public PersonService(){
        this.ps = new PersonRepositoryImpl();
    }
    public boolean addPerson(Person p){
        if (!ps.save(p)){
            return false;
        }
        return true;
    }

    public List<Person>  getAllPerson(){
        return ps.getAll();
    }

    public Optional<Person> nguoiTNMax(){
        return ps.getAll().stream().max(Comparator.comparing(Person::tinhThuNhap));
    }

    public List<Person> dsThuNhapMax(){
        double max = Double.NEGATIVE_INFINITY;
        List<Person> listMax = new ArrayList<>();
        List<Person> listAll = ps.getAll();
        for (Person p: listAll){
            double thuNhap = p.tinhThuNhap();
            if (max < thuNhap){
                max = thuNhap;
                listMax.clear();
                listMax.add(p);
            } else if (thuNhap == max) {
                listMax.add(p);
            }
        }
        return listMax;
    }

    public List<Person> dsThuNhapGiamDan(){
        return ps.getAll().stream().sorted(Comparator.comparing(Person::tinhThuNhap).reversed()).toList();
    }
}
