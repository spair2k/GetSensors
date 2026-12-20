package com.example.getsensors;

/** Plain data holder used by SensorAdapter to render one sensor row. */
public class SensorEntry {
    private String name;
    private String value;

    public SensorEntry(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
