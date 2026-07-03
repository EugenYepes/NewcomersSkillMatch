package com.skillmatch.domain;

public class ClientProgressDTO {
    private User client;
    private int totalApplications;

    public ClientProgressDTO(User client, int totalApplications) {
        this.client = client;
        this.totalApplications = totalApplications;
    }

    public User getClient() {
        return client;
    }

    public void setClient(User client) {
        this.client = client;
    }

    public int getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(int totalApplications) {
        this.totalApplications = totalApplications;
    }
}
