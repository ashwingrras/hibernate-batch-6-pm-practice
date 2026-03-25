package org.example.relations.manytomany;

import org.example.GetConnection;
import org.example.relations.onetomany.Users;
import org.hibernate.Session;

import java.util.List;

public class Main {

    Session session = null;
    public static void main(String[] args) {
        Main main = new Main();
        main.openConnection();
//        main.create();
        main.read();
        main.closeConnection();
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
    public void create()
    {
//         Student student = new Student();
//         Courses courses = new Courses();
//         Junction junction = new Junction();
//
//         student.setName("vikas");
//         session.save(student);
//
//         courses.setCourseName("js");
//         session.save(courses);
//
//         junction.setStudent(student);
//         junction.setCourses(courses);
//         session.save(junction);
    }
    public void read()
    {
//        List<Junction> usersData = session.createQuery("from Junction", Junction.class).getResultList();
//
//         for(Junction junction : usersData )
//         {
//             System.out.println(
//                     "student id : " + junction.getStudent().getId()+
//                     "\nname : " + junction.getStudent().getName()+
//                     "\ncourse : " + junction.getCourses().getCourseName()
//             );
//         }

        List<Student> usersData = session.createQuery("from Student", Student.class).getResultList();
        for(Student student : usersData )
        {
            System.out.println(
                    "student id : " + student.getId()+
                            "\nname : " + student.getName()
            );
            int counter = 0;
            for(Junction junction : student.getJunction())
            {
                System.out.println(
                        "course " + (++counter) + " : " + junction.getCourses().getCourseName()
                );
            }
        }

//        List<Courses> courseData = session.createQuery("from Courses", Courses.class).getResultList();
//
//        for(Courses course : courseData )
//        {
//            int counter = 0;
//            for(Junction junction : course.getJunction())
//            {
//                System.out.println(
//                        "student id : " + junction.getStudent().getId()+
//                        "\nstudent name : " + junction.getStudent().getName()+
//                                "\ncoursename " + (++counter) +" : "+ course.getCourseName()
//                );
//            }
//        }
    }

}
