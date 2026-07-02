package com.rocha.clean_code.service.notification;

import com.rocha.clean_code.input.WhatsaAppInput;
import com.rocha.clean_code.processor.NotificationProcessor;
import org.springframework.stereotype.Service;

@Service
public class WhatsAppService implements NotificationProcessor<WhatsaAppInput> {

    @Override
    public void sendNotification(WhatsaAppInput notification) {
        System.out.println("Sending WhatsApp message: " + notification);
    }
}
