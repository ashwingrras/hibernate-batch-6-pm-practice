package org.example.relations.onetomany;

import org.example.GetConnection;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class Main {

    Session session = null;
    public static void main(String[] args) {

        Main main = new Main();
        main.openConnection();
//        main.create();
//        main.read();
        main.closeConnection();
    }
    public void create()
    {
        Users users = new Users();
        users.setName("vakul");
        users.setEmail("abc@gmail.com");
        users.setMobileNo("1534567890");

        Address address1 = new Address();
        address1.setUsers(users);
        address1.setHouseNo("D-275");
        address1.setStreet("asd");
        address1.setCity("jaipur");
        address1.setState("raj");
        session.save(address1);

        Address address2 = new Address();
        address2.setUsers(users);
        address2.setHouseNo("D-276");
        address2.setStreet("asd");
        address2.setCity("jaipur");
        address2.setState("raj");
        session.save(address2);

        Address address3 = new Address();
        address3.setUsers(users);
        address3.setHouseNo("D-277");
        address3.setStreet("asd");
        address3.setCity("jaipur");
        address3.setState("raj");
        session.save(address3);

        List<Address> addresses = new ArrayList<>();
        addresses.add(address1);
        addresses.add(address2);
        addresses.add(address3);
        users.setAddress(addresses);
        session.save(users);

    }
    public void read()
    {
        List<Users> usersData = session.createQuery("from Users", Users.class).getResultList();
        for(Users users : usersData)
        {
            int counter = 0;
            System.out.println(
                    "id : " + users.getId() +
                     "\nname : "  + users.getName()+
                     "\nemail : " + users.getEmail()+
                     "\nmobileno : " + users.getMobileNo()
            );
            for(Address address : users.getAddress())
            {

                    System.out.println(
                            "address " + (++counter) + " : " + address.getHouseNo()+
                                    "\nstreet" + address.getStreet()+
                                    "\ncity" + address.getCity()+
                                    "\nstate" + address.getState()
                    );
                System.out.println();


            }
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
