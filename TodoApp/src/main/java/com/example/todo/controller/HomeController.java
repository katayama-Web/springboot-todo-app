package com.example.todo.controller;



import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.todo.entity.Todo;
import com.example.todo.form.TodoForm;
import com.example.todo.service.TodoService;

@Controller
public class HomeController {
	
	private final TodoService todoService;
	
	public HomeController(TodoService todoService) {
		this.todoService = todoService;
	}

	@GetMapping("/")
	public String home(Model model) {
		
		model.addAttribute("todoForm", new TodoForm());
		model.addAttribute("todos", todoService.findAll());
		
		return "index";
	}
	
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Integer id, Model model) {
		
		Todo todo = todoService.findById(id);
		
		model.addAttribute("todo",todo);
		
		return "edit";
	}
	
	@PostMapping("/add")
	public String addTodo(@Valid @ModelAttribute TodoForm todoForm,
			BindingResult bindingResult,
			Model model) {
		
		if(bindingResult.hasErrors()) {
			model.addAttribute("todos",todoService.findAll());
			return "index";
		}
		Todo todo = new Todo();
		todo.setTitle(todoForm.getTitle());
		
		todoService.save(todo);
		
		return "redirect:/";
		
	}
	
	@PostMapping("/edit/{id}")
	public String update(@PathVariable Integer id,
						@RequestParam String title) {
		
		todoService.update(id, title);
		
		return "redirect:/";
	}
	
	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Integer id){
		
		todoService.delete(id);
		
		return "redirect:/";
	}
}
	