package com.apibility.ui.utils;

import java.util.HashMap;

public class MapContainer extends HashMap<String, Object> {

    public MapContainer() {

    }

    public MapContainer(String key, Object value){
        put(key, value);
    }

    public String getString(String key){
        Object value = get(key);
        if(value == null)
            return null;

        if(!(value instanceof String)){
            throw new ClassCastException("Value is not a String");
        }
        return (String) value;
    }

    public <T> T getValue(String key, Class<T> classVal){

        return (T) get(key);
    }
}
