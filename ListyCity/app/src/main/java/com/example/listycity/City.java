package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable{
    private String city;
    private String province;

    /**
     * Constructs a City object
     * @param city
     * The name of the city
     * @param province
     * The province the city is in
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Getter method for the city name
     * @return
     * The name of the city
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Getter method for the province name
     * @return
     * The province the city is in
     */
    String getCityProvince() {
        return this.province;
    }

    /**
     * Lexicographically compares the name of the city to the name of another city
     * @param o the object to be compared.
     * @return
     * A positive integer if city name is lexicographically greater than city name of o
     * A negative integer if city name is lexicographically less than city name of o
     * 0 if city name is lexicographically equal to city name of o
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
}
