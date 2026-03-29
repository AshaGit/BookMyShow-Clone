package com.moviebooking.service.strategy;

import com.moviebooking.entity.Show;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 50% discount on every third ticket.
 */
@Component
@Order(1)
public class ThirdTicketDiscountStrategy implements PricingStrategy {

    @Value("${booking.offers.third-ticket-discount-percent:50}")
    private double discountPercent;

    @Override
    public boolean isApplicable(Show show, int ticketCount) {
        return ticketCount >= 3;
    }

    @Override
    public double calculateDiscount(double totalAmount, Show show, int ticketCount) {
        // Every 3rd ticket gets 50% off. Discount = (number of 3rd tickets) * (avg price per ticket) * discount%
        int discountedTickets = ticketCount / 3;
        double avgPricePerTicket = totalAmount / ticketCount;
        return discountedTickets * avgPricePerTicket * (discountPercent / 100.0);
    }

    @Override
    public String getDescription() {
        return "50% discount on every 3rd ticket";
    }
}
