package com.desafio1.desafio.service;

import com.desafio1.desafio.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;

    public double total(Order order) {
        double discountAmount = order.getBasic() * (order.getDiscount() / 100);
        double valueWithDiscount = order.getBasic() - discountAmount;
        double shipping = shippingService.shipment(order);
        return valueWithDiscount + shipping;
    }
}
