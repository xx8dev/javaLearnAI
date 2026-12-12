package learning.task027;

import java.util.Optional;

public class TicketPriceFormatter {
    public static String describe(Optional<Integer> priceRubles){
        if (priceRubles == null   || priceRubles.stream().anyMatch(price -> price < 0)){
            throw new IllegalArgumentException();
        }
        return priceRubles
                .map(price -> "Цена билета: " + price + " руб.")
                .orElse("Билет не найден");


    }
}
