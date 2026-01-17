package com.spring.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.entity.StudentEntity;
import com.spring.service.StudentService;

@Controller
public class StudentController{
	@Autowired
	StudentService studentService;
	
	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("message", "Welcome to Spring MVC Example");
		return "index";
	}

	@GetMapping("/addStudent")
	public String addStudent(Model model) {
		model.addAttribute("message", "Welcome to Spring MVC Example");
		return "addStudent";
	}

	@GetMapping("/viewStudent")
	public String viewStudent(Model model) {
		model.addAttribute("studentList", studentService.getAllStudentList());
		return "viewStudents";
	}
	
//	@PostMapping("/addStudent")
	@RequestMapping(value="/addStudent",method=RequestMethod.POST)
	public String addStudentData(@ModelAttribute StudentEntity studentEntity,Model model) {
		studentService.addStudent(studentEntity);
		model.addAttribute("message", "Student Added Successfully");
		return "addStudent";
	}
	
	@GetMapping("/deleteStudent")
	public String deleteStudent(@RequestParam("sid") int sid,Model model) {
		studentService.deleteStudent(sid);
		model.addAttribute("studentList", studentService.getAllStudentList());
		model.addAttribute("message","Student Deleted Successfully");
		return "viewStudents";
	}
	
	@GetMapping("/updateStudent/{sid}")
	public String updateStudent(@PathVariable("sid") int sid,Model model) {
		model.addAttribute("studentObj", studentService.getStudentById(sid));
		return "updateStudentForm";
	}
	
	@RequestMapping(value="/updateStudent",method=RequestMethod.POST)
	public String updateStudentData(@ModelAttribute StudentEntity studentEntity,Model model) {
		studentService.updateStudent(studentEntity);
		model.addAttribute("message", "Student Updated Successfully");
		model.addAttribute("studentList", studentService.getAllStudentList());
		return "viewStudents";
	}
	

}