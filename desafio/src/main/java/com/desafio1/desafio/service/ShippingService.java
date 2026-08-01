package com.desafio1.desafio.service;

import com.desafio1.desafio.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public Double shipment(Order order) {
        if (order.getBasic() < 100.0) {
            order.setBasic(order.getBasic() + 20.0);
        } else if (order.getBasic() >= 100.0) {
            order.setBasic(order.getBasic() + 12.0);
        } else {
            order.setBasic(order.getBasic());
        }

        return order.getBasic();
    }
}
