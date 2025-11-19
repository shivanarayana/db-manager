package com.example.test_manager.dto;

import javax.persistence.*;

@Entity
@Table(name = "health_urls")
public class HealthUrl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String url;

    public Integer getId() { return id; }

    public String getUrl() { return url; }

    public void setUrl(String url) { this.url = url; }
}

