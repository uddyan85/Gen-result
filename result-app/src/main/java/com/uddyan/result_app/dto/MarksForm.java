package com.uddyan.result_app.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MarksForm {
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
}
