package com.example.rest_client.client.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rest_client.client.dtos.TodoDto;
import com.example.rest_client.client.service.RestClientService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/todos")
public class TodoController {

    private final RestClientService restClientService;

    @GetMapping
    public ResponseEntity<List<TodoDto>> findAll() {
        return ResponseEntity.ok(restClientService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(restClientService.findById(id));
    }
    
    @PostMapping
    public ResponseEntity<TodoDto> create(@RequestBody TodoDto todo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(restClientService.create(todo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoDto> update(@PathVariable Long id, @RequestBody TodoDto todo) {
        return ResponseEntity.status(HttpStatus.OK).body(restClientService.update(id, todo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        restClientService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Todo deleted successfully");
    }

}
