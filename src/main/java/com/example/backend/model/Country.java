package com.example.backend.model;
//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.io.Serializable;
import java.util.List;

public class Country implements Serializable {
    String name;
    String capital;
    long population;
    long area;
    List<Integer> latlng;
    String flag;

    public Country(String name, String capital, long population, long area, List<Integer> latlng, String flag) {
        this.name = name;
        this.capital = capital;
        this.population = population;
        this.area = area;
        this.latlng = latlng;
        this.flag = flag;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCapital() {
        return this.capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public long getPopulation() {
        return this.population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }

    public long getArea() {
        return this.area;
    }

    public void setArea(long area) {
        this.area = area;
    }

    public List<Integer> getLatlng() {
        return this.latlng;
    }

    public void setLatlng(List<Integer> latlng) {
        this.latlng = latlng;
    }

    public String getFlag() {
        return this.flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }
}
