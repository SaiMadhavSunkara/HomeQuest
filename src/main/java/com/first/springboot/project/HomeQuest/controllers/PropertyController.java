package com.first.springboot.project.HomeQuest.controllers;

import com.first.springboot.project.HomeQuest.model.Property;
import com.first.springboot.project.HomeQuest.services.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PropertyController {

    private PropertyService propertyService;

    @Autowired
    public void setPropertyService(PropertyService propertyService) {
        this.propertyService = propertyService;
    }


    @GetMapping("api/public/properties")
    public List<Property> getProperties() {
        return propertyService.getProperties() ;
    }

    @PostMapping("api/public/properties")
    public String createProperty(@RequestBody Property property) {
        propertyService.addProperty(property);
        return "cart added successfully";
    }
}
