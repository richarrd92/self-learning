package com.example.rest_client.client.service;

import java.util.List;

import com.example.rest_client.client.dtos.TodoDto;

public interface RestClientService {

    // Fetch todos from the API
    List<TodoDto> findAll();

    // Fetch a single todo by ID from the API
    TodoDto findById(Long id);

    // Create a new todo via the API
    TodoDto create(TodoDto todo);

    // Update an existing todo via the API
    TodoDto update(Long id, TodoDto todo);

    // Delete a todo by ID via the API
    void delete(Long id);

}