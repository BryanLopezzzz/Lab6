package com.example.backend.view;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//


import com.example.countriesbackend.logic.Country;
import com.example.countriesbackend.logic.Service;
import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import java.util.List;

@Path("/countries")
@PermitAll
public class Countries {
    public Countries() {
    }

    @GET
    @Produces({"application/json"})
    public List<Country> find(@DefaultValue("") @QueryParam("name") String name) {
        return Service.instance().find(name);
    }

    @GET
    @Path("{name}")
    @Produces({"application/json"})
    public Country read(@PathParam("name") String name) {
        try {
            return Service.instance().read(name);
        } catch (Exception var3) {
            throw new NotFoundException();
        }
    }

    @DELETE
    @Path("{name}")
    public void delete(@PathParam("name") String name) {
        Service.instance().delete(name);
    }
}
