package org.example.dao;

import java.util.Collection;

public interface GenericDAO<T> {

    void save(final T entity);

    void delete(final T entity);

    T findOne(final Integer id);

    Collection<T> findAll();
}
