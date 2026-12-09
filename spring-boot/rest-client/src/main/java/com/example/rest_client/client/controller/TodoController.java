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
import com.example.rest_client.client.service.RestClientServiceV2;

import lombok.RequiredArgsConstructor;

/**
 * The client that calls the remote Todo API. There are two ways to provide it;
 * swap the field type below to choose one.
 *
 * 1. RestClientService (imperative): a plain interface implemented by
 *    RestClientServiceImpl, which builds each request by hand with Spring's
 *    RestClient. Use it when you need full control over each call, such as
 *    custom headers, error handling, or response processing per request.
 *
 * 2. RestClientServiceV2 (declarative): an interface annotated with
 *    {@code @HttpExchange}. It has no hand-written implementation; Spring
 *    generates a proxy at runtime, registered in HttpServiceClientConfig via
 *    {@code @ImportHttpServices}. Use it to cut boilerplate when the calls are
 *    plain CRUD mappings to the remote endpoints.
 *
 * V2 is used here because these calls are simple CRUD with no special
 * handling, so the declarative client does the same job with less code.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/todos")
public class TodoController {


    private final RestClientServiceV2 restClientService;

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
