package com.example.ecommerce_Java.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "catergories")
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String code;

//    public Long getId() {return id;}
//    public void setId(Long id) {this.id = id;}


    public Long getId() {
        return id;
    }

//    public String getName() {return name;}
//    public void setName(String name) {this.name = name;}
//
//    public String getCode() {return code;}
//    public void setCode(String code) {this.code = code;}


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
