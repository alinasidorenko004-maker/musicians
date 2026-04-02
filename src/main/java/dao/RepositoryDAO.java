package dao;

import java.util.List;

public interface RepositoryDAO<T> {

    Long insert(T obj) throws Exception;

    void update(T obj) throws Exception;

    void delete(Long id) throws Exception;

    T findById(Long id) throws Exception;

    List<T> findAll() throws Exception;
}