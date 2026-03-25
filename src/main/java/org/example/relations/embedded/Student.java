package org.example.relations.embedded;

import javax.persistence.*;

@Entity
public class Student {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private long id;

      private String name;

      @Embedded
      private Address address;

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

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
