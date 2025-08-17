package com.cjc.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cjc.model.Student;
import com.cjc.service.StudentService;

@Controller
public class StudentController {
	private StudentService service;
	public StudentController(StudentService service) {
		super();
		this.service = service;
	}

	@RequestMapping(value="/")
	public String landingPage() { 
		
		
		return "index";
    }
	
	@RequestMapping(value="/log")
	public String logPage() {
		return "login";
	}
	
	@RequestMapping(value="/reg")
	public String regPage() {
		return "register";
	}
	
	@RequestMapping(value="/login")
	public String loginCheck(@RequestParam String username,@RequestParam String password,Model model) {
		System.out.println(username +":"+password);
		boolean loginCheck=service.loginCheck(username, password);
		if(loginCheck) 
		{
			List<Student> list = service.getAllStudents();
			
			model.addAttribute("list",list);
			return "success";
		}else {
			String msg="INVALID CREDENTIALS";
			model.addAttribute("msg",msg);
			return "index";
		}
		
	    
	}
	
	@RequestMapping(value="/register")
	public String registerStudent(@ModelAttribute Student student) {
		
		
		service.saveStudent(student);
		
		
		return "index";
	}
	@RequestMapping(value="/delete")
	public String deleteData(@RequestParam int id,ModelMap model) {
		
		List<Student> list=service.deleteStudent(id);
		model.addAttribute("list",list);
		
		return "success";
	}
	
	@RequestMapping(value="/edit")
	public String editData(@RequestParam int id,Model model) {
		
		Student student=service.editStudent(id);
		model.addAttribute("student",student);
		return "update";
	}
	@RequestMapping(value="/update")
	public ModelAndView updateData(@ModelAttribute Student student) {
		//update in DB
		List<Student> list=service.updateStudent(student);
		ModelAndView mv=new ModelAndView();
		mv.addObject("list",list);
		mv.setViewName("success");
		return mv;
		
		
	}
	
	
	
	
}
