package ru.yandex.practicum.delivery;

/**
 * Скоропортящаяся посылка: базовая стоимость единицы веса — 3 и срок хранения.
 */
public class PerishableParcel extends Parcel {
    private static final int BASE_COST = 3;
    private final int timeToLive;

    public PerishableParcel(
            String description,
            int weight,
            String deliveryAddress,
            int sendDay,
            int timeToLive
    ) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    protected int baseCost() {
        return BASE_COST;
    }

    /**
     * Посылка считается испорченной, если срок её хранения уже истёк.
     */
    public boolean isExpired(int currentDay) {
        return getSendDay() + timeToLive < currentDay;
    }

    public int getTimeToLive() {
        return timeToLive;
    }
}
