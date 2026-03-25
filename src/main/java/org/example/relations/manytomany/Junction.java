package org.example.relations.manytomany;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "junction")
public class Junction implements Serializable {

        @Id
        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name  = "student_id")
        private Student student;

        @Id
        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "course_id")
        private Courses courses;

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Courses getCourses() {
        return courses;
    }

    public void setCourses(Courses courses) {
        this.courses = courses;
    }
}
