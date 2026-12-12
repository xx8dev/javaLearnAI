package learning.task027;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Task027TicketPriceFormatterTest {
    @Test
    void hasRequiredPublicStaticMethod() throws NoSuchMethodException {
        Method method = TicketPriceFormatter.class.getMethod("describe", Optional.class);

        assertTrue(Modifier.isPublic(TicketPriceFormatter.class.getModifiers()));
        assertTrue(Modifier.isPublic(method.getModifiers()));
        assertTrue(Modifier.isStatic(method.getModifiers()));
        assertEquals(String.class, method.getReturnType());
    }

    @Test
    void formatsFoundPrice() {
        assertEquals("Цена билета: 450 руб.",
                TicketPriceFormatter.describe(Optional.of(450)));
    }

    @Test
    void acceptsZeroPrice() {
        assertEquals("Цена билета: 0 руб.",
                TicketPriceFormatter.describe(Optional.of(0)));
    }

    @Test
    void returnsFallbackForEmptyOptional() {
        assertEquals("Билет не найден",
                TicketPriceFormatter.describe(Optional.empty()));
    }

    @Test
    void rejectsNullOptional() {
        assertThrows(IllegalArgumentException.class,
                () -> TicketPriceFormatter.describe(null));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> TicketPriceFormatter.describe(Optional.of(-1)));
    }
}
