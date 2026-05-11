package com.uddyan.result_app.repo;

import com.uddyan.result_app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

    Optional<Student> findByRollNumber(String rollNumber);
    Optional<Student> findByRollNumberAndDOB(String rollNumber, LocalDate dob);

}
