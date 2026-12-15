package ru.yandex.practicum.delivery;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerishableParcelTest {
    private final PerishableParcel parcel =
            new PerishableParcel("Пирог", 2, "Тверь", 10, 3);

    @Test
    void notExpiredBeforeDeadline() {
        assertFalse(parcel.isExpired(12));
    }

    @Test
    void notExpiredOnDeadline() {
        assertFalse(parcel.isExpired(13));
    }

    @Test
    void expiredAfterDeadline() {
        assertTrue(parcel.isExpired(14));
    }
}
