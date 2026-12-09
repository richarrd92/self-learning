package com.example.rest_client.client.service;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.springframework.web.service.annotation.PutExchange;

import com.example.rest_client.client.dtos.TodoDto;


/**
 * 
 * RestClientServiceV2
 * 
 * This interface defines the contract for a REST client service that interacts with a remote API to perform CRUD operations on Todo entities.
 * It uses Spring's declarative HTTP client annotations to specify the HTTP methods and endpoints for each operation.
 * 
 */
@HttpExchange("https://jsonplaceholder.typicode.com/todos")
public interface RestClientServiceV2 {

    @GetExchange
    List<TodoDto> findAll();

    @GetExchange("/{id}")
    TodoDto findById(@PathVariable Long id);

    @PostExchange
    TodoDto create(@RequestBody TodoDto todo);

    @PutExchange("/{id}")
    TodoDto update(@PathVariable Long id, @RequestBody TodoDto todo);

    @DeleteExchange("/{id}")
    void delete(@PathVariable Long id);
}
