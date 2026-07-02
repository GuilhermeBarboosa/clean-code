package com.rocha.clean_code.service.plan;

import com.rocha.clean_code.entity.Order;
import com.rocha.clean_code.interfaces.CalculatePlanPrice;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
public class CalculatePriceService {
   private final List<CalculatePlanPrice> calculatePlanPrices;

   public CalculatePriceService(List<CalculatePlanPrice> calculatePlanPrices) {
        this.calculatePlanPrices = calculatePlanPrices;
    }

    public BigDecimal calculatePrice(Order order, BigDecimal totalPrice) {
        CalculatePlanPrice calculatePlanPrice = calculatePlanPrices.stream()
                .filter(s -> Objects.equals(s.getTypePlan(), order.getOrderType()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Order type not found: " + order.getOrderType()));

        BigDecimal discountedPrice= calculatePlanPrice.calculateDiscountPlan(totalPrice);
        System.out.println("Order type: " + calculatePlanPrice.getTypePlan() + ", Total price: " + totalPrice + ", Discounted price: " + discountedPrice);
        return discountedPrice;
    }


}
