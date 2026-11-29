package org.example.Util;

import org.example.Model.CustomerDTO;

import java.util.List;

public class usage implements CrudRepository<CustomerDTO,Integer>{
    @Override
    public List<CustomerDTO> getAll() {
        return List.of();
    }

    @Override
    public CustomerDTO getAllById(CustomerDTO id) {
        return null;
    }

    @Override
    public void save(CustomerDTO customerDTO) {

    }

    @Override
    public void update(CustomerDTO customerDTO) {

    }
}
