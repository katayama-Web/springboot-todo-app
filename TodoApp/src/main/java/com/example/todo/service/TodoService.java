package com.example.todo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoService {

	private final TodoRepository todoRepository;
	
	public TodoService(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}
	
	public List<Todo> findAll(){
		return todoRepository.findAll();
	}
	
	public void save(Todo todo) {
		todoRepository.save(todo);
	}
	
	public Todo findById(Integer id) {
		return todoRepository.findById(id).orElseThrow();
	}
	
	public void update(Integer id, String title) {
		Todo todo = todoRepository.findById(id).orElseThrow();
		todo.setTitle(title);
		todoRepository.save(todo);
	}
	
	public void delete(Integer id) {
		todoRepository.deleteById(id);
	}
}
