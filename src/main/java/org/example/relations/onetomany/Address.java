package org.example.relations.onetomany;

import javax.persistence.*;

@Entity
@Table(name = "address")
public class Address {

       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       private long id;

       @Column(name = "house_no")
       private String houseNo;

       @Column(name = "street")
       private String Street;

       @Column(name = "city")
       private String city;

       @Column(name = "state")
       private String state;

       @ManyToOne
       @MapsId
       @JoinColumn(name = "user_id")
       private Users users;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getHouseNo() {
        return houseNo;
    }

    public void setHouseNo(String houseNo) {
        this.houseNo = houseNo;
    }

    public String getStreet() {
        return Street;
    }

    public void setStreet(String street) {
        Street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }
}
