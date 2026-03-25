package org.example.relations.w_o_onetoone;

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
        Users users = new Users();
        users.setName("vikas");
        users.setEmail("abc@gmail.com");
        users.setMobileNo("1234567890");


        Address address = new Address();
        address.setHouseNo("D-375");
        address.setStreet("asd");
        address.setCity("jaipur");
        address.setState("raj");
        address.setUsers(users);
        session.save(address);

        users.setAddress(address);
        session.save(users);
    }
    public void read()
    {
        List<org.example.relations.onetomany.Users> usersData = session.createQuery("from Users", org.example.relations.onetomany.Users.class).getResultList();
        for(org.example.relations.onetomany.Users users : usersData)
        {
            System.out.println(
                    "id : " + users.getId() +
                            "\nname : "  + users.getName()+
                            "\nemail : " + users.getEmail()+
                            "\nmobileno : " + users.getMobileNo()
//                            "address " +  " : " + users.getAddress()
//                            "\nstreet" + users.getStreet()+
//                            "\ncity" + address.getCity()+
//                            "\nstate" + address.getState()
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
