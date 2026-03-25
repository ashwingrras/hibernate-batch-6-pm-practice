package org.example.relations.manytomany;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "courses")
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String courseName;

    @OneToMany(mappedBy = "courses" , fetch = FetchType.EAGER)
    private List<Junction> junction;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public List<Junction> getJunction() {
        return junction;
    }

    public void setJunction(List<Junction> junction) {
        this.junction = junction;
    }
}
