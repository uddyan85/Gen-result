package com.uddyan.result_app.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.uddyan.result_app.model.Mark;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentForm {

    @NotBlank(message = "Name is required!!")
    private String name;
    @NotBlank(message = "Father Name is required!!")
    private String fatherName;
    @NotBlank(message = "Mother Name is required!!")
    private String motherName;
    @NotBlank(message = "Roll No is required!!")
    private String rollNumber;
    @NotBlank(message = "Email is required!!")
    private String email;
    @NotBlank(message = "Address is required!!")
    private String address;
    @NotBlank(message = "Gender is required!!")
    private String gender;
    @NotBlank(message = "Blood Group is required!!")
    private String bloodGroup;
//    @NotBlank(message = "DOB is required!!")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate DOB;
    @NotBlank(message = "Institute Name is required!!")
    private String instituteName;
    @NotBlank(message = "Course is required!!")
    private String course;
    @NotBlank(message = "Branch is required!!")
    private String branch;
    @NotBlank(message = "Year/Semster is required!!")
    private String semYear;
    @NotBlank(message = "Section is required!!")
    private String section;
//    @NotBlank(message = "Academic Year is required!!")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate academicYear;

    private List<MarksForm> markList = new ArrayList<>();
}
