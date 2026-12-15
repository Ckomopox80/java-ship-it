package ru.yandex.practicum.delivery;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class ParcelBoxTest {
    @Test
    void addsParcelWhenThereIsEnoughSpace() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        StandardParcel first = new StandardParcel("Книга", 4, "Москва", 1);
        StandardParcel second = new StandardParcel("Тетрадь", 5, "Москва", 1);

        box.addParcel(first);
        box.addParcel(second);

        assertEquals(2, box.getAllParcels().size());
        assertEquals("Книга", box.getAllParcels().get(0).getDescription());
        assertEquals("Тетрадь", box.getAllParcels().get(1).getDescription());
    }

    @Test
    void acceptsParcelExactlyAtMaxWeight() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        StandardParcel parcel = new StandardParcel("Тяжёлая книга", 10, "Москва", 1);

        box.addParcel(parcel);

        assertEquals(1, box.getAllParcels().size());
    }

    @Test
    void doesNotAddParcelWhenWeightIsExceeded() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        StandardParcel accepted = new StandardParcel("Книга", 4, "Москва", 1);
        StandardParcel exact = new StandardParcel("Тетрадь", 6, "Москва", 1);
        StandardParcel rejected = new StandardParcel("Словарь", 1, "Москва", 1);

        box.addParcel(accepted);
        box.addParcel(exact);
        box.addParcel(rejected);

        assertEquals(2, box.getAllParcels().size());
        assertFalse(box.getAllParcels().contains(rejected));
    }
}
