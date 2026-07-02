package com.rocha.clean_code.service;

import com.rocha.clean_code.entity.Order;
import com.rocha.clean_code.input.EmailInput;
import com.rocha.clean_code.repository.OrderRepository;
import com.rocha.clean_code.service.notification.EmailProcessor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderPersistenceService {

    private final EmailProcessor notification;
    private final OrderRepository orderRepository;
    private final InvoiceService invoiceService;
    private final LogService logService;
    public OrderPersistenceService(EmailProcessor notification,
                                   OrderRepository orderRepository,
                                   InvoiceService invoiceService,
                                   LogService logService) {
        this.notification = notification;
        this.orderRepository = orderRepository;
        this.invoiceService = invoiceService;
        this.logService = logService;
    }

    public void persistOrder(Order order, BigDecimal totalPrice, BigDecimal totalShipping) {
        System.out.println("Saving order...");
        this.orderRepository.save(order);
        System.out.println("Generating invoice...");
        this.invoiceService.generateInvoice(order);
        System.out.println("Sending email...");
        this.notification.sendNotification(new EmailInput());
        System.out.println("Generating log...");
        this.logService.generateLogOrder(order);
        System.out.println("Order total: " + totalPrice);
    }

}
