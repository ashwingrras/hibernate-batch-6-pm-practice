package org.example.relations.tightonetoone;

import org.example.GetConnection;
import org.hibernate.Session;

import java.util.List;

public class Main {

    Session session = null;
    public static void main(String[] args) {

        Main main = new Main();
        main.openConnection();
        main.create();
        main.read();
        main.closeConnection();
    }
    public void create()
    {
        Address address = new Address();
        address.setHouseNo("D-275");
        address.setStreet("asd");
        address.setCity("jaipur");
        address.setState("raj");
        session.save(address);

        Users users = new Users();
        users.setName("vakul");
        users.setEmail("abc@gmail.com");
        users.setMobileNo("1234567890");
        users.setAddress(address);
        session.save(users);
    }
    public void read()
    {
        List<Users> usersData = session.createQuery("from Users", Users.class).getResultList();
        for(Users users : usersData)
        {
            System.out.println(
                    "id : " + users.getId() +
                     "\nname : "  + users.getName()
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
