package org.example.collections.map_example;

import javax.persistence.*;
import java.util.Map;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ElementCollection
    @MapKeyColumn(name = "role") // Column for the map key
    @Column(name = "project_description") // Column for the map value
    @CollectionTable(name = "employee_projects", joinColumns = @JoinColumn(name = "employee_id"))
    private Map<String, String> projects;

    public Employee() {
    }

    public Employee(String name, Map<String, String> projects) {
        this.name = name;
        this.projects = projects;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, String> getProjects() {
        return projects;
    }

    public void setProjects(Map<String, String> projects) {
        this.projects = projects;
    }
}

