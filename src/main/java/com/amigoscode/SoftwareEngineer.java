package com.amigoscode;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

// Connect to db: docker exec -it postgres-spring-boot psql -U nquartey17 -d amigos -> \c amigos
@Entity
public class SoftwareEngineer {

    @Id //Makes Integer id primary and the other variables columns
    @GeneratedValue(strategy = GenerationType.IDENTITY) //auto generate id
    private Integer id;
    private String name;
    private String techStack;

    //No argument constructor
    public SoftwareEngineer() {}

    public SoftwareEngineer(Integer id, String name, String techStack) {
        this.id = id;
        this.name = name;
        this.techStack = techStack;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTechStack() {
        return techStack;
    }

    public void setTechStack(String techStack) {
        this.techStack = techStack;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof SoftwareEngineer that)) return false;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(techStack, that.techStack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, techStack);
    }
}
