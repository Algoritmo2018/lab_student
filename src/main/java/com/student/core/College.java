package com.student.core;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import jakarta.xml.bind.annotation.XmlRootElement;

@JsonInclude(Include.NON_NULL)
@XmlRootElement
public class College {

    private String name;
    private String street;
    private String city;
    private String state;

    public College() {
    }

    public College(String name, String street, String city, String state) {
        this.name = name;
        this.street = street;
        this.city = city;
        this.state = state;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
    @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    College college = (College) o;
    return java.util.Objects.equals(name, college.name) &&
           java.util.Objects.equals(street, college.street) &&
           java.util.Objects.equals(city, college.city) &&
           java.util.Objects.equals(state, college.state);
}

@Override
public int hashCode() {
    return java.util.Objects.hash(name, street, city, state);
}
}