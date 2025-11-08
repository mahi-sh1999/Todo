package com.example.webapp.dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import com.example.webapp.pojos.Todo;

import jakarta.validation.Valid;
@Service
public class TodoService {

	
	public TodoService() {
		super();
		// TODO Auto-generated constructor stub
	}


	private static  List<Todo> todo = new ArrayList<Todo>();
	private static int todoCount=0;
	
	static {
		
		todo.add(new Todo(++todoCount, "in28minutes", "learn java 1", LocalDate.now().plusYears(1), false));
		todo.add(new Todo(++todoCount, "in28minutes", "learn Dev ops 1 ", LocalDate.now().plusYears(1), false));

		todo.add(new Todo(++todoCount, "in28minutes", "learn full stack Development 1", LocalDate.now().plusYears(1), false));
		todo.add(new Todo(++todoCount, "in28minutes", "learn Angular 1", LocalDate.now().plusYears(1), false));

	}
	
	
	public  List<Todo> findByUsername(String userName){
		Predicate<? super Todo> predicate=todos->todos.getUserName().equalsIgnoreCase(userName);

		return  todo.stream().filter(predicate).toList();
	}
public void addTodo(String userName, String description, LocalDate targetDate,boolean done) {
		
		Todo todos= new Todo(++todoCount, userName, description, targetDate, done);
		todo.add(todos);
	}

public void deleteById(int id) {
	
	//todo.getId()==id
	//todo->todo.getId()==id
	Predicate<? super Todo> predicate=todos->todos.getId()==id;
	
	todo.removeIf(predicate);
}


public Todo findById(int id) {
	Predicate<? super Todo> predicate=todos->todos.getId()==id;
	Todo todos=todo.stream().filter(predicate).findFirst().get();
	
	return todos;
	
}
public void updateTodo(@Valid Todo todo) {
	// TODO Auto-generated method stub
	deleteById(todo.getId());
	TodoService.todo.add(todo);
	
}
}
