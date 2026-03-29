package com.moviebooking.service.strategy;

import com.moviebooking.entity.Show;

/**
 * Strategy Pattern: Different pricing strategies for ticket discounts.
 */
public interface PricingStrategy {
    boolean isApplicable(Show show, int ticketCount);
    double calculateDiscount(double totalAmount, Show show, int ticketCount);
    String getDescription();
}
