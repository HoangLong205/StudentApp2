package com.example.demo2.service;

import com.example.demo2.model.Student;
import com.example.demo2.repository.StudentRepository;
import com.example.demo2.util.PagingHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repo;

    public List<Student> findAll(String q, String sort, String dir, int page, int size) {
        List<Student> list = repo.findAll();

        // filter q by id or name (case-insensitive)
        if (q != null && !q.trim().isEmpty()) {
            String ql = q.trim().toLowerCase();
            list = list.stream()
                    .filter(s -> s.getId().toLowerCase().contains(ql) || s.getName().toLowerCase().contains(ql))
                    .collect(Collectors.toList());
        }

        // sort
        Comparator<Student> cmp;
        switch (sort) {
            case "name": cmp = Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER); break;
            case "gpa": cmp = Comparator.comparingDouble(Student::getGpa); break;
            default: cmp = Comparator.comparing(Student::getId, String.CASE_INSENSITIVE_ORDER); break;
        }
        if ("desc".equalsIgnoreCase(dir)) cmp = cmp.reversed();
        list.sort(cmp);

        // pagination
        return PagingHelper.page(list, page, size);
    }

    public int countFiltered(String q) {
        if (q == null || q.trim().isEmpty()) return repo.findAll().size();
        String ql = q.trim().toLowerCase();
        return (int) repo.findAll().stream()
                .filter(s -> s.getId().toLowerCase().contains(ql) || s.getName().toLowerCase().contains(ql))
                .count();
    }

    public Optional<Student> findById(String id) {
        return repo.findById(id);
    }

    public Map<String, String> validateForCreate(Student s) {
        Map<String,String> errors = new HashMap<>();
        if (s.getId() == null || s.getId().isEmpty())
            errors.put("id","Mã sinh viên không được để trống");
        else if (s.getId().length() < 3 || s.getId().length() > 20)
            errors.put("id","Độ dài mã 3–20 ký tự");
        else if (repo.existsById(s.getId()))
            errors.put("id","Mã đã tồn tại");

        if (s.getName() == null || s.getName().trim().isEmpty())
            errors.put("name","Họ tên không được để trống");

        if (Double.isNaN(s.getGpa()) || s.getGpa() < 0.0 || s.getGpa() > 10.0)
            errors.put("gpa","GPA phải trong khoảng 0.0 – 10.0");

        return errors;
    }

    public Map<String, String> validateForUpdate(String id, Student s) {
        Map<String,String> errors = new HashMap<>();
        if (!repo.existsById(id)) {
            errors.put("global","Sinh viên không tồn tại");
            return errors;
        }
        // id not editable in this example. Validate name/gpa
        if (s.getName() == null || s.getName().trim().isEmpty())
            errors.put("name","Họ tên không được để trống");
        if (Double.isNaN(s.getGpa()) || s.getGpa() < 0.0 || s.getGpa() > 10.0)
            errors.put("gpa","GPA phải trong khoảng 0.0 – 10.0");
        return errors;
    }

    public void create(Student s) {
        repo.save(s);
    }

    public void update(String id, Student s) {
        // preserve id
        Student existing = repo.findById(id).orElseThrow();
        existing.setName(s.getName());
        existing.setGpa(s.getGpa());
        repo.save(existing);
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
}