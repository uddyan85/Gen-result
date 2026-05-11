package com.uddyan.result_app.repo;

import com.uddyan.result_app.model.Mark;
import com.uddyan.result_app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarkRepo extends JpaRepository<Mark, Long> {

    List<Mark> findByStudent(Student student);

}
