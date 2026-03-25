package org.example.relations.embedded;

import org.example.GetConnection;
import org.hibernate.Session;

import java.util.List;

public class Main {

    Session session = null;
    public static void main(String[] args) {
       Main main = new Main();
        main.openConnection();
//         main.create();
         main.read();
        main.closeConnection();
    }
    public void openConnection()
    {
        session = GetConnection.receiveSession();
    }
    public void create()
    {
        Trainer trainer = new Trainer();
        Student student = new Student();
        Address address1 = new Address();
        Address address2 = new Address();

        address1.setHouseNo("D-275");
        address2.setHouseNo("D-276");
        student.setName("vakul");
        trainer.setName("ashwin");
        student.setAddress(address1);
        trainer.setAddress(address2);

        session.save(trainer);
        session.save(student);

    }
    public void read()
    {
         List<Student> studentData = session.createQuery("from Student" , Student.class).getResultList();

         for(Student st : studentData)
         {
             System.out.println( st.getId() + " " + st.getName() + " " + st.getAddress().getHouseNo());
         }
    }
    public void closeConnection()
    {
        session.getTransaction().commit();
        session.close();
    }
}
