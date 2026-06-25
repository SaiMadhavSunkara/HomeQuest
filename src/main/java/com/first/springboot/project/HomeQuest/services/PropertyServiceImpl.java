package com.first.springboot.project.HomeQuest.services;

import com.first.springboot.project.HomeQuest.model.Property;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PropertyServiceImpl implements PropertyService{

    private List<Property> properties = new ArrayList<Property>();

    @Override
    public List<Property> getProperties() {
        return properties;
    }

    @Override
    public void addProperty(Property property) {
        properties.add(property);
    }
}
