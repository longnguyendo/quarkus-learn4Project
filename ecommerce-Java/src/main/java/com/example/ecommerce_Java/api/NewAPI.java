package com.example.ecommerce_Java.api;

import com.example.ecommerce_Java.dto.NewDTO;
import org.springframework.web.bind.annotation.*;

import com.example.ecommerce_Java.dto.NewDTO;

import java.util.ArrayList;
import java.util.List;

@RestController
public class NewAPI {

    private final List<NewDTO> newsList = new ArrayList<>();

    @PostMapping("/new")
    public NewDTO createNew(@RequestBody NewDTO model) {
        newsList.add(model);
        return model;
    }
    @GetMapping("/getnews")
    public List<NewDTO> getNewsList() {
        return newsList;
    }
}
