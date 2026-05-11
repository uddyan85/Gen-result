package com.uddyan.result_app.controller;

import com.uddyan.result_app.dto.StudentForm;
import com.uddyan.result_app.model.Student;
import com.uddyan.result_app.repo.StudentRepo;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private StudentRepo studentRepo;
    private ModelMapper modelMapper;

    public AdminController(StudentRepo studentRepo, ModelMapper modelMapper) {
        this.studentRepo = studentRepo;
        this.modelMapper = modelMapper;
    }

    @PostMapping("/result-page")
    public String redirectHandler(){
        return "redirect:/admin/add-result";
    }

    @GetMapping("/add-result")
    public String addResultForm(Principal principal, Model model){
        StudentForm studentForm=new StudentForm();

        String name = principal.getName();

//        studentForm.setDOB(LocalDate.now());
        List<String> genderList =new ArrayList<>();
        genderList.add("Male");
        genderList.add("Female");
        genderList.add("Other");

        model.addAttribute("studentForm",studentForm);
        model.addAttribute("genderList",genderList);
        model.addAttribute("name",name);
        return "admin/add_result";
    }

    @RequestMapping(value = "/add-result-action", method = RequestMethod.POST)
    public String processAddResultForm(@Valid @ModelAttribute StudentForm studentForm,
                                       BindingResult bindingResult,
                                       Model model){

        if (bindingResult.hasErrors()){
            List<String> genderList =new ArrayList<>();
            genderList.add("Male");
            genderList.add("Female");
            genderList.add("Other");

            model.addAttribute("genderList",genderList);
            return "admin/add_result";
        }
//        convert student form to student entity
        Student student=modelMapper.map(studentForm, Student.class);
        student.setStudentId(UUID.randomUUID().toString());
        studentRepo.save(student);
        return "redirect:/admin/add-result?message=add student successfully";
    }
}
