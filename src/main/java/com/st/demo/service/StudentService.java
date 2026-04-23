package com.st.demo.service;

import com.st.demo.entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<Student> getAll();
    Optional<Student> getById(Long id);
    Student save(Student student);
    Student update(Long id, Student student);
    void delete(Long id);
    void deleteAll();
}
