package com.example.todo.form;

import jakarta.validation.constraints.NotBlank;

public class TodoForm {

	@NotBlank(message = "タイトルを入力してください。")
	private String title;
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
}
