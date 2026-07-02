package com.rocha.clean_code.service;

import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    public void generateInvoice(Object order) {
        System.out.println("Invoice generated for the order.");
    }

}
