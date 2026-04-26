package org.global.airtransportation.enums;

public enum FlightStatus {

    /**
     * Рейс доступен для бронирования (примерно за месяц до вылета)
     */
    SCHEDULED,

    /**
     * Рейс доступен для регистрации (за сутки), не задержан
     */
    ON_TIME,

    /**
     * Рейс доступен для регистрации, но задержан
     */
    DELAYED,

    /**
     * Самолет уже вылетел
     */
    DEPARTED,

    /**
     * Самолет прибыл в пункт назначения
     */
    ARRIVED,

    /**
     * Рейс отменен
     */
    CANCELLED
}