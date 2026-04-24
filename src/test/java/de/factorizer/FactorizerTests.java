package de.factorizer;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class FactorizerTests {
    private final Factorizer factorizer = Factorizer.getInstance();

    @Test
    void testFactorizeZero() {
        assertTrue(factorizer.factorize(0L).isEmpty());
    }

    @Test
    void testRegularCases() {
        assertTrue(factorizer.factorize(1L).isEmpty());
        assertEquals(List.of(2L), factorizer.factorize(2L));
        assertEquals(List.of(3L), factorizer.factorize(3L));
        assertEquals(List.of(2L, 2L), factorizer.factorize(4L));
        assertEquals(List.of(3L, 3L, 3L), factorizer.factorize(27L));
        assertEquals(List.of(2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L, 2L), factorizer.factorize(65536L));
        assertEquals(List.of(7L, 23L, 59L, 1153L), factorizer.factorize(10952347L));
        assertEquals(List.of(100000039L), factorizer.factorize(100000039L));
    }

    @Test
    void testOrderAgnosticMatchExample() {
        List<Long> actual = factorizer.factorize(12L);
        assertThat(actual, containsInAnyOrder(2L, 2L, 3L));
    }

    @Test
    void testCornerCases() {
        assertTrue(factorizer.factorize(0L).isEmpty());
        assertTrue(factorizer.factorize(2147483646L).size() > 1);
        assertEquals(List.of(2147483647L), factorizer.factorize(2147483647L));
    }

    @Test
    void testExceptionCases() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class, () -> factorizer.factorize(-1L));
        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class, () -> factorizer.factorize(-10L));
        IllegalArgumentException ex3 = assertThrows(IllegalArgumentException.class, () -> factorizer.factorize(-2147483648L));
        assertEquals("negative argument", ex1.getMessage());
        assertEquals("negative argument", ex2.getMessage());
        assertEquals("negative argument", ex3.getMessage());
    }
}
