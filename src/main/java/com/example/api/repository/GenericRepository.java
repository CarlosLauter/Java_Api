package com.example.api.repository;

import java.util.List;
import java.util.Optional;

/** Padrão REPOSITORY: o service não sabe onde/como os dados são guardados. */
public interface GenericRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    boolean deleteById(ID id);
}
