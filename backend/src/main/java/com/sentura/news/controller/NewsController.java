package com.sentura.news.controller;

import com.sentura.news.model.News;
import com.sentura.news.service.NewsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/news")
public class NewsController {

    private final NewsService service;

    public NewsController(NewsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<News> create(@Valid @RequestBody News news) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(news)); // 201
    }

    @GetMapping
    public List<News> getAll() {
        return service.findAll(); // 200
    }

    @GetMapping("/{id}")
    public ResponseEntity<News> getOne(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)                          // 200
                .orElse(ResponseEntity.notFound().build());       // 404
    }

    @PutMapping("/{id}")
    public ResponseEntity<News> update(@PathVariable Long id, @Valid @RequestBody News news) {
        return service.update(id, news)
                .map(ResponseEntity::ok)                          // 200
                .orElse(ResponseEntity.notFound().build());       // 404
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.delete(id)
                ? ResponseEntity.noContent().build()              // 204
                : ResponseEntity.notFound().build();              // 404
    }
}
