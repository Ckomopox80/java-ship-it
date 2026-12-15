package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Коробка для посылок одного типа с ограничением по суммарному весу.
 */
public class ParcelBox<T extends Parcel> {
    private final int maxWeight;
    private final List<T> parcels = new ArrayList<>();
    private int currentWeight;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (currentWeight + parcel.getWeight() > maxWeight) {
            System.out.println("Посылка <<" + parcel.getDescription()
                    + ">> не помещается в коробку: превышен максимальный вес.");
            return;
        }

        parcels.add(parcel);
        currentWeight += parcel.getWeight();
    }

    public List<T> getAllParcels() {
        return Collections.unmodifiableList(new ArrayList<>(parcels));
    }
}
