package com.example.listycitylab6;

/**
 * This is a class that defines a city
 */

public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * City constructor
     * @param city
     * Set the city
     * @param province
     * Set the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     *
     * @return
     * Return string of city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     *
     * @return
     * Return string of province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     *
     * @param
     * o the object to be compared.
     * @return
     * Returns 0 when strings are equal, otherwise returns a difference
     */
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
}
