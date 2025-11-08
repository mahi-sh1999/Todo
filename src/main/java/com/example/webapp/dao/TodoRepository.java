package com.example.webapp.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.webapp.pojos.Todo;
@Repository
public interface TodoRepository extends JpaRepository<Todo, Integer> {
	
	
	public List<Todo> findByUserName(String userName);

}
