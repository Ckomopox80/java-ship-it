package ru.yandex.practicum.delivery;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeliveryCostTest {
    @Test
    void standardParcelCost() {
        Parcel parcel = new StandardParcel("Книга", 5, "Москва", 1);

        assertEquals(10, parcel.calculateDeliveryCost());
    }

    @Test
    void fragileParcelCost() {
        Parcel parcel = new FragileParcel("Ваза", 3, "Санкт-Петербург", 2);

        assertEquals(12, parcel.calculateDeliveryCost());
    }

    @Test
    void perishableParcelCost() {
        Parcel parcel = new PerishableParcel("Пирог", 4, "Тверь", 3, 2);

        assertEquals(12, parcel.calculateDeliveryCost());
    }

    @Test
    void zeroWeightCostsNothing() {
        Parcel parcel = new StandardParcel("Пустой конверт", 0, "Казань", 4);

        assertEquals(0, parcel.calculateDeliveryCost());
    }
}
