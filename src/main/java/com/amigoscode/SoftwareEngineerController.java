package com.amigoscode;

import org.springframework.web.bind.annotation.*;

import java.util.List;

// Anything that accepts requests from client or exposes rest endpoints should be named controller
@RestController
@RequestMapping("api/v1/software-engineers") // api/v1 for version 1
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    //Getmapping to retrieve, deletemapping to delete, putmapping to put, postmapping to post
    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        return softwareEngineerService.getAllSoftwareEngineers();
    }

    @GetMapping("{id}")
    public SoftwareEngineer getEngineerById(@PathVariable Integer id) {
        return softwareEngineerService.getSoftwareEngineerById(id);
    }


    //Not good practice, just for the sake of the tutorial
    @PostMapping
    public void addNewSoftwareEngineer(@RequestBody SoftwareEngineer softwareEngineer) {
        softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
    }
}
