package com.example.listycitylab6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import kotlin.contracts.Returns;

/**
 * This is a class that keeps track of our city objects
 */

public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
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
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Check if a city appears in list
     * @param city
     * City to check for an appearance in the list
     * @return
     * Returns 1 if city appears in the list, 0 if it isn't present
     */
    public int hasCity(City city) {
        if (cities.contains(city)) return 1;
        else return 0;
    }

    /**
     * Checks if a city is present in the list. If it's present the city is deleted
     * @param city
     * City to delete from the list
     */
    public void delete(City city) {
        if (cities.contains(city)) cities.remove(city);
        else throw new RuntimeException();
    }

    /**
     * Count the number of cities in a list
     * @return
     * Integer representing the number of cities
     */
    public int countCities() {
        return cities.size()-1;
    }


}
