package com.meliphar.QuanLyKho.controller;

import com.meliphar.QuanLyKho.service.BaseCrudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public abstract  class BaseCrudController<T,ID> {
    protected final BaseCrudService<T, ID> service;

    protected BaseCrudController(BaseCrudService<T, ID> service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<T> create(@RequestBody T entity) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.create(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<T> update(
            @PathVariable ID id,
            @RequestBody T entity
    ) {
        return ResponseEntity.ok(service.update(id, entity));
    }

    @GetMapping("/{id}")
    public ResponseEntity<T> getById(@PathVariable ID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<T>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable ID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
