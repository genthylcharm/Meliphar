package com.meliphar.QuanLyKho.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface BaseCrudService<T,ID>{
    T create(T entity);

    T update(ID id, T entity);

    T getById(ID id);

    List<T> getAll();

    void delete(ID id);
}
