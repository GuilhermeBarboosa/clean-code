package com.rocha.clean_code.service;

import com.rocha.clean_code.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class LogService {

    public void generateLogOrder(Order order) {
        System.out.println("Log generated for the order.");
    }

}
