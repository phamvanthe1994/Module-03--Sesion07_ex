package re.com.repository;

import re.com.model.Student;

import java.util.List;

public interface Repository {
    boolean save(Student student);

    boolean update(Student student);

    boolean delete(Student student);

    Student findById(Integer id);

    List<Student> findAll();

    ;
}
