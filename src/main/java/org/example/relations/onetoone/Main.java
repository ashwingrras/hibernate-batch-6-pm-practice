package org.example.relations.onetoone;

import org.example.GetConnection;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class Main {

    Session session = null;
    public static void main(String[] args) {

        Main main = new Main();
        main.openConnection();
        //main.create();
        main.read();
        main.closeConnection();
    }
    public void create()
    {
        Users users = new Users();
        users.setName("vakul");
        users.setEmail("abc@gmail.com");
        users.setMobileNo("1234567890");

        Address address = new Address();
        address.setHouseNo("D-275");
        address.setStreet("asd");
        address.setCity("jaipur");
        address.setState("raj");
        address.setUsers(users);
        //users.setAddress(address);
        session.save(address);


        session.save(users);
    }
    public void read()
    {
        List<Users> usersData = session.createQuery("from Users", Users.class).getResultList();
        for(Users users : usersData)
        {
            System.out.println(
                    "id : " + users.getId() +
                     "\nname : "  + users.getName()+
                     "\naddress : " + users.getAddress().getHouseNo()
            );
        }
    }
    public void openConnection()
    {
        session = GetConnection.receiveSession();
    }
    public void closeConnection()
    {
        session.getTransaction().commit();
        session.close();
    }
}
