package com.amigoscode;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Anything that accepts requests from client or exposes rest endpoints should be named controller
@RestController
@RequestMapping("api/v1/software-engineers") // api/v1 for version 1
public class SoftwareEngineerController {

    //Getmapping to retrieve, deletemapping to delete, putmapping to put, postmapping to post
    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        return List.of(new SoftwareEngineer(1,"James","js, node, react, tailwindcss"),
                new SoftwareEngineer(2,"Jamila","java, spring, springboot"));
    }
}
