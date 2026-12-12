package learning.task026;

import java.util.List;
import java.util.Optional;

public class TicketPriceSearch {
    public static Optional<Integer> findFirstAtMost(List<Integer> prices, int maxPrice){
        if (prices == null || prices.stream().anyMatch(pric -> pric == null) ){
            throw new IllegalArgumentException();
        }
        if (maxPrice < 0 || prices.stream().anyMatch(price -> price < 0)) {

            throw new IllegalArgumentException();
        }

        return prices.stream()
                .filter(cost -> cost <= maxPrice)
                .findFirst();

    }

}

