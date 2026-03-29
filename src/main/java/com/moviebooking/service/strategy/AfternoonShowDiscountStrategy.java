package com.moviebooking.service.strategy;

import com.moviebooking.entity.Show;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 20% discount for afternoon shows (12:00 - 17:00).
 */
@Component
@Order(2)
public class AfternoonShowDiscountStrategy implements PricingStrategy {

    @Value("${booking.offers.afternoon-show-discount-percent:20}")
    private double discountPercent;

    @Value("${booking.offers.afternoon-start-hour:12}")
    private int afternoonStartHour;

    @Value("${booking.offers.afternoon-end-hour:17}")
    private int afternoonEndHour;

    @Override
    public boolean isApplicable(Show show, int ticketCount) {
        int showHour = show.getStartTime().getHour();
        return showHour >= afternoonStartHour && showHour < afternoonEndHour;
    }

    @Override
    public double calculateDiscount(double totalAmount, Show show, int ticketCount) {
        return totalAmount * (discountPercent / 100.0);
    }

    @Override
    public String getDescription() {
        return "20% discount for afternoon shows (12PM - 5PM)";
    }
}
