package com.uddyan.result_app.model;

import jakarta.persistence.*;

@Entity
@Table(name="Student_marks")
public class Mark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long marksId;
    private String subjectName;
    private Integer maxMarks;
    private Integer obtMarks;
    private Integer eseMax;
    private Integer eseObt;
    private Integer ctMax;
    private Integer ctObt;
    private Integer taMax;
    private Integer taObt;
    private Double totalMark;
    private Double gradePoint;
    private Integer creditPoint;

    @ManyToOne
    private Student student;
}
