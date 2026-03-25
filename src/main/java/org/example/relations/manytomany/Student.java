package org.example.relations.manytomany;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
      private long id;

      private String name;

      @OneToMany(mappedBy = "student" , fetch = FetchType.EAGER)
      private List<Junction> junction;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Junction> getJunction() {
        return junction;
    }

    public void setJunction(List<Junction> junction) {
        this.junction = junction;
    }
}
