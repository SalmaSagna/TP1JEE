package com.example.tp1.Repository;

import java.util.List;

public interface GenericDAO<T> {
    void add(T entite);
    T findById(int id);
    List<T> getAll();
    void update(T entite);
    void delete(T entite);
}
