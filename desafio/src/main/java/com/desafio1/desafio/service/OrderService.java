package com.desafio1.desafio.service;

import com.desafio1.desafio.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

   public double total(Order order, Double shipping) {
       double discountAmount = order.getBasic() * (order.getDiscount() / 100);
       double valueWithDiscount = order.getBasic() - discountAmount;
       return valueWithDiscount + shipping;
   }
}
