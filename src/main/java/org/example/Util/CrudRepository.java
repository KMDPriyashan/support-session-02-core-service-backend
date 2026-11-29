package org.example.Util;

import org.example.Model.CustomerDTO;

import java.util.List;

public interface CrudRepository <T,id>{
    List<T> getAll();
    T getAllById (T id);
    void save(T t);
    void update(T t);
}
//diamand block / diament parametrs -> meke athulen vatenne type ekak