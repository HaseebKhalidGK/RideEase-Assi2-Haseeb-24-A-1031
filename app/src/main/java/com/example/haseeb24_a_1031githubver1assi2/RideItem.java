package com.example.haseeb24_a_1031githubver1assi2;

public class RideItem {
    private String id;
    private String route;
    private String details;

    public RideItem(String id, String route, String details) {
        this.id = id;
        this.route = route;
        this.details = details;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
