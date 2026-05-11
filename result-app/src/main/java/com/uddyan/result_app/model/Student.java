package com.uddyan.result_app.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="student_details")
public class Student {

	@Id
	private String studentId;
	private String name;
	private String fatherName;
	private String motherName;
	private String rollNumber;
	private String email;
	@Column(length = 1000)
	private String address;
	private String gender;
	private String bloodGroup;
	private LocalDate DOB;
	private String instituteName;
	private String course;
	private String branch;
	private String semYear;
	private String section;
	private LocalDate academicYear;

	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Mark> markList= new ArrayList<>();

}
