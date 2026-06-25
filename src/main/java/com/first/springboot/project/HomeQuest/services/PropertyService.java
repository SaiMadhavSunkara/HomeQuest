package com.first.springboot.project.HomeQuest.services;

import com.first.springboot.project.HomeQuest.model.Property;

import java.util.ArrayList;
import java.util.List;

public interface PropertyService {

    public List<Property> getProperties();

    public void addProperty(Property property);
}
