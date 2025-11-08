package com.example.webapp;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.webapp.dao.TodoRepository;
import com.example.webapp.dao.TodoService;
import com.example.webapp.pojos.Todo;

import jakarta.validation.Valid;

@Controller
public class TodoControllerjpa {
	private TodoService todoservice;
	
	private TodoRepository todorespRepository;

	public TodoControllerjpa(TodoService todoservice,TodoRepository todorespRepository) {
		super();
		this.todoservice = todoservice;
		this.todorespRepository=todorespRepository;
	}
	




	@RequestMapping("list-todo")
	public String listAllTodos(ModelMap model){
		
		 String username=getLoggedInUserName();
		List<Todo> todos = todorespRepository.findByUserName(username);
            model.addAttribute("todo", todos);
		 
		 return "list-todo";
	}
	private String getLoggedInUserName() {
		Authentication authenticaiton= SecurityContextHolder.getContext().getAuthentication();
		return authenticaiton.getName();
	}
	
	@RequestMapping(value = "add-todo",method = RequestMethod.GET)
	public String showNewTodoPAge(ModelMap model){
		String userName =(String) model.get("name");
		Todo todo= new Todo(0, userName, "", LocalDate.now().plusYears(1), false);
	    model.put("todo", todo);

        return "todo";
	}
	

	@RequestMapping(value = "add-todo",method = RequestMethod.POST)
	public String addNewTodo(ModelMap model,@Valid Todo todo, BindingResult result){
		
		
		if(result.hasErrors()) {
			return "todo";
		}
		
		String userName =getLoggedInUserName();
		todo.setUserName(userName);
	    todorespRepository.save(todo);		
        return "redirect:list-todo";
	}
	@RequestMapping("delete-todo")
	public String deleteTodo(@RequestParam int id) {
		
		
		
	//	todoservice.deleteById(id);
		todorespRepository.deleteById(id);
		return "redirect:list-todo";
		
	}
	
	@RequestMapping(value = "update-todo", method = RequestMethod.GET)
	public String showupdateTodo(@RequestParam int id,ModelMap model) {
		
	Todo todo=todorespRepository.findById(id).get();
	model.addAttribute("todo", todo);
		return "todo";
	}
	@RequestMapping(value = "update-todo", method = RequestMethod.POST)
	public String updateTodo( ModelMap map, @Valid Todo todo,BindingResult result) {
		
		
		if(result.hasErrors()) {
			return "todo";
		}
		String userName =getLoggedInUserName();
		todo.setUserName(userName);
		todorespRepository.save(todo);	
				
		return "redirect:list-todo";
	}
	
	
	

}
