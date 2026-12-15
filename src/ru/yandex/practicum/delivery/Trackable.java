package ru.yandex.practicum.delivery;

/**
 * Отправление, для которого можно запросить обновление местоположения.
 */
public interface Trackable {
    void reportStatus(String newLocation);
}
