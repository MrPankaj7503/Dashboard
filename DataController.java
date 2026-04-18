package com.dashboard.controller;

import com.dashboard.model.DataPoint;
import com.dashboard.service.DataService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class DataController {

    private final DataService service;

    public DataController(DataService service) {
        this.service = service;
    }

    @GetMapping("/api/data")
    public List<DataPoint> getData() {
        return service.getData();
    }
}