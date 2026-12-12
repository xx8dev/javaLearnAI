package learning.task028;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TicketDiscountCalculatorTest {
    @ParameterizedTest
    @CsvSource({
            "12500,3,12125",
            "99,10,90",
            "1000,100,0",
            "1000,0,1000",
            "1001,4,961"
    })
    void caculateTest(int ticketPriceRubles, int discountPercent, int result){
        assertEquals(result,TicketDiscountCalculator.calculateFinalPrice(ticketPriceRubles,discountPercent));
    }
    @Test
    void rejectsInvalidPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> TicketDiscountCalculator.calculateFinalPrice(-1, 10));
    }
    @Test
    void rejectsInvalidPercent() {
        assertThrows(IllegalArgumentException.class,
                () -> TicketDiscountCalculator.calculateFinalPrice(12, 101));
    }
}
