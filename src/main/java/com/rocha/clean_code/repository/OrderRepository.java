package com.rocha.clean_code.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    public void save(Object order) {
        System.out.println("Order saved to the database.");
    }

}
