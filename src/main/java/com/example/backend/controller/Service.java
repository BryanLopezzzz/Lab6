package com.example.backend.controller;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Service {
    private static Service uniqueInstance;
    HashMap<String, Country> countries = new HashMap();

    public static Service instance() {
        if (uniqueInstance == null) {
            uniqueInstance = new Service();
        }

        return uniqueInstance;
    }

    private Service() {
        Country c = new Country("Argentina", "Buenos Aires", 43590400L, 2780400L, new ArrayList(Arrays.asList(-34, -64)), "https://flagcdn.com/ar.svg");
        this.countries.put(c.name, c);
        c = new Country("Belize", "Belmopan", 370300L, 22966L, new ArrayList(Arrays.asList(17, -88)), "https://flagcdn.com/bo.svg");
        this.countries.put(c.name, c);
    }

    public Country read(String name) throws Exception {
        Country c = (Country)this.countries.get(name);
        if (c != null) {
            return c;
        } else {
            throw new Exception("Country does not exist");
        }
    }

    public List<Country> find(String patron) {
        return (List)this.countries.values().stream().filter((c) -> c.name.contains(patron)).collect(Collectors.toList());
    }

    public void delete(String name) {
        this.countries.remove(name);
    }
}
