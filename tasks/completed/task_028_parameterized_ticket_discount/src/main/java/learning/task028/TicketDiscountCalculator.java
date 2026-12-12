package learning.task028;

public class TicketDiscountCalculator {
    public static int calculateFinalPrice(int ticketPriceRubles, int discountPercent){
        if (ticketPriceRubles < 0 || ticketPriceRubles > 1_000_000 || discountPercent < 0 || discountPercent > 100){
            throw new IllegalArgumentException();
        }
        int discountRubles = ticketPriceRubles * discountPercent / 100;
        int finalPrice = ticketPriceRubles - discountRubles;
        return finalPrice;
    }
}
