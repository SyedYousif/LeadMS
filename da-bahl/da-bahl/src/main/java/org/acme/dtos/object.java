package org.acme.dtos;

public class object {
    private String name;
    private String action;

    public object(String name, String action){
        this.name = name;
        this.action = action;
    }

    public String getAction() {
        return action;
    }

    public String getName() {
        return name;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setName(String name) {
        this.name = name;
    }
}
