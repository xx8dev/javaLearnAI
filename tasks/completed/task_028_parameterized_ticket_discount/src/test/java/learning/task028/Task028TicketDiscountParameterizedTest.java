package learning.task028;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Task028TicketDiscountParameterizedTest {
    @Test
    void hasRequiredPublicStaticMethod() throws NoSuchMethodException {
        Method method = TicketDiscountCalculator.class.getMethod(
                "calculateFinalPrice", int.class, int.class);

        assertTrue(Modifier.isPublic(TicketDiscountCalculator.class.getModifiers()));
        assertTrue(Modifier.isPublic(method.getModifiers()));
        assertTrue(Modifier.isStatic(method.getModifiers()));
        assertEquals(int.class, method.getReturnType());
    }

    @Test
    void calculatesFinalPrice() {
        assertEquals(12_125,
                TicketDiscountCalculator.calculateFinalPrice(12_500, 3));
    }

    @Test
    void discardsFractionalDiscountPart() {
        assertEquals(90,
                TicketDiscountCalculator.calculateFinalPrice(99, 10));
    }

    @Test
    void acceptsZeroPriceAndZeroDiscount() {
        assertEquals(0,
                TicketDiscountCalculator.calculateFinalPrice(0, 0));
    }

    @Test
    void acceptsMaximumPriceAndFullDiscount() {
        assertEquals(0,
                TicketDiscountCalculator.calculateFinalPrice(1_000_000, 100));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> TicketDiscountCalculator.calculateFinalPrice(-1, 10));
    }

    @Test
    void rejectsPriceAboveMaximum() {
        assertThrows(IllegalArgumentException.class,
                () -> TicketDiscountCalculator.calculateFinalPrice(1_000_001, 10));
    }

    @Test
    void rejectsNegativeDiscountPercent() {
        assertThrows(IllegalArgumentException.class,
                () -> TicketDiscountCalculator.calculateFinalPrice(100, -1));
    }

    @Test
    void rejectsDiscountPercentAboveOneHundred() {
        assertThrows(IllegalArgumentException.class,
                () -> TicketDiscountCalculator.calculateFinalPrice(100, 101));
    }

    @Test
    void learnerWroteParameterizedTestWithAtLeastFiveCases() {
        boolean found = Arrays.stream(TicketDiscountCalculatorTest.class.getDeclaredMethods())
                .anyMatch(method -> {
                    CsvSource source = method.getAnnotation(CsvSource.class);
                    return method.isAnnotationPresent(ParameterizedTest.class)
                            && source != null
                            && source.value().length >= 5;
                });

        assertTrue(found,
                "Add a @ParameterizedTest using @CsvSource with at least five rows");
    }
}
