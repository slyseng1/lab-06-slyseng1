package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects.
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     * The sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This evaluates whether or not a city exists in the list
     * @param city
     * The existence of this city in the list is evaluated
     * @return
     * True if the city is in the list, and false if it is not
     */
    public Boolean hasCity(City city) {
        for (City c : this.cities) {
            if (c.getCityName().equals(city.getCityName()) && (c.getCityProvince().equals(city.getCityProvince()))) {
                return true;
            }
        }
        return false;
    }

    /**
     * This deletes a city from the list if the city exists in the list
     * @param city
     * This is the city to be deleted from the list
     * @throws IllegalArgumentException If the city does not exist in the list
     */
    public void delete(City city) {
        for (City c : cities) {
            if (c.getCityName().equals(city.getCityName()) && (c.getCityProvince().equals(city.getCityProvince()))) {
                cities.remove(c);
            }
        }
        throw new IllegalArgumentException();
    }

    /**
     * Returns an the number of cities in the list
     * @return
     * An int value equal to the number of cities in the list
     */
    public int countCities() {
        return cities.size();
    }
}
