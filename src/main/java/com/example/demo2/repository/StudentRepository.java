package com.example.demo2.repository;

import com.example.demo2.model.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {
    @Autowired
    private JdbcTemplate jdbc;

    private final RowMapper<Student> mapper = new RowMapper<Student>() {
        @Override
        public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Student(
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getDouble("gpa")
            );
        }
    };

    @PostConstruct
    public void init() {
        // Tạo bảng + dữ liệu mẫu khi khởi động
        jdbc.execute("CREATE TABLE IF NOT EXISTS students (" +
                "id VARCHAR(20) PRIMARY KEY," +
                "name VARCHAR(100) NOT NULL," +
                "gpa DOUBLE NOT NULL)");

        if (count() == 0) {
            jdbc.update("INSERT INTO students(id,name,gpa) VALUES (?,?,?)", "S001","Nguyễn Văn A",8.5);
            jdbc.update("INSERT INTO students(id,name,gpa) VALUES (?,?,?)", "S002","Trần Thị B",7.2);
            jdbc.update("INSERT INTO students(id,name,gpa) VALUES (?,?,?)", "S003","Lê Văn C",5.4);
        }
    }

    public List<Student> findAll() {
        return jdbc.query("SELECT * FROM students", mapper);
    }

    public Optional<Student> findById(String id) {
        List<Student> list = jdbc.query("SELECT * FROM students WHERE id=?", mapper, id);
        return list.stream().findFirst();
    }

    public boolean existsById(String id) {
        Integer cnt = jdbc.queryForObject("SELECT COUNT(*) FROM students WHERE id=?", Integer.class, id);
        return cnt != null && cnt > 0;
    }

    public void save(Student s) {
        if (existsById(s.getId())) {
            jdbc.update("UPDATE students SET name=?, gpa=? WHERE id=?", s.getName(), s.getGpa(), s.getId());
        } else {
            jdbc.update("INSERT INTO students(id,name,gpa) VALUES (?,?,?)", s.getId(), s.getName(), s.getGpa());
        }
    }

    public void deleteById(String id) {
        jdbc.update("DELETE FROM students WHERE id=?", id);
    }

    public int count() {
        Integer cnt = jdbc.queryForObject("SELECT COUNT(*) FROM students", Integer.class);
        return cnt != null ? cnt : 0;
    }
}