package com.example.rest_client.client.service.impl;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.rest_client.client.dtos.TodoDto;
import com.example.rest_client.client.service.RestClientService;

@Service
public class RestClientServiceImpl implements RestClientService {

    private final RestClient restClient;
    private static final String TODOS_API = "/todos";

    // Constructor injection of RestClient.Builder
    public RestClientServiceImpl(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://jsonplaceholder.typicode.com/")
                .defaultHeader("Accept", "application/json").build();
    }

    @Override
    public List<TodoDto> findAll() {
        return restClient.get()
                .uri(TODOS_API)
                .retrieve().onStatus(HttpStatusCode::isError, (req, res) -> {
                    throw new IllegalStateException("Error fetching todos");
                })
                .body(new ParameterizedTypeReference<List<TodoDto>>() {
                });
    }

    @Override
    public TodoDto findById(Long id) {
        return restClient.get()
                .uri(TODOS_API + "/" + id)
                .retrieve().onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                    throw new IllegalStateException("Error fetching todo with ID: " + id);
                })
                .body(TodoDto.class);
    }

    @Override
    public TodoDto create(TodoDto todo) {
        return restClient.post()
                .uri(TODOS_API)
                .body(todo)
                .retrieve()
                .body(TodoDto.class);
    }

    @Override
    public TodoDto update(Long id, TodoDto todo) {
        return restClient.put()
                .uri(TODOS_API + "/{id}", id)
                .body(todo)
                .retrieve()
                .body(TodoDto.class);
    }

    @Override
    public void delete(Long id) {
        restClient.delete()
                .uri(TODOS_API + "/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }

}
