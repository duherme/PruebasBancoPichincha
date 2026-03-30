package com.demoblaze.model;

/**
 * Modelo que representa los datos del formulario de compra de DemoBlaze.
 * Usa patrón Builder para facilitar la construcción y legibilidad en los tests.
 */
public class OrderData {

    private final String name;
    private final String country;
    private final String city;
    private final String creditCard;
    private final String month;
    private final String year;

    private OrderData(Builder builder) {
        this.name       = builder.name;
        this.country    = builder.country;
        this.city       = builder.city;
        this.creditCard = builder.creditCard;
        this.month      = builder.month;
        this.year       = builder.year;
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public String getName()       { return name; }
    public String getCountry()    { return country; }
    public String getCity()       { return city; }
    public String getCreditCard() { return creditCard; }
    public String getMonth()      { return month; }
    public String getYear()       { return year; }

    @Override
    public String toString() {
        return "OrderData{name='" + name + "', country='" + country + "', city='" + city + "'}";
    }

    // ── Builder ──────────────────────────────────────────────────────────────
    public static class Builder {
        private String name;
        private String country;
        private String city;
        private String creditCard;
        private String month;
        private String year;

        public Builder name(String name)             { this.name = name;             return this; }
        public Builder country(String country)       { this.country = country;       return this; }
        public Builder city(String city)             { this.city = city;             return this; }
        public Builder creditCard(String creditCard) { this.creditCard = creditCard; return this; }
        public Builder month(String month)           { this.month = month;           return this; }
        public Builder year(String year)             { this.year = year;             return this; }

        public OrderData build() {
            return new OrderData(this);
        }
    }
}

