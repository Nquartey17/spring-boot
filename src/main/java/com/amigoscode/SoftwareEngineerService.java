package com.amigoscode;

import org.springframework.stereotype.Service;

import java.util.List;

//Handles everything with business logic
@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEngineer> getAllSoftwareEngineers(){
        return softwareEngineerRepository.findAll(); //.stream().map("class") is better practice but not for this project
    }

}
