package com.example.todo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;

@Component
public class DataLoader implements CommandLineRunner{

	
	private final TodoRepository todoRepository;
	
	public DataLoader(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}
	
	@Override
	public void run(String... args){
	
		if(todoRepository.count() == 0) {
			todoRepository.save(new Todo("Spring Bootを勉強する"));
			todoRepository.save(new Todo("ポートフォリオを作成する"));
			todoRepository.save(new Todo("GitHubへ公開する"));
		}
		
	}

}
