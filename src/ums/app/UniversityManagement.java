package ums.app;

import ums.models.Faculty;
import ums.models.Person;
import ums.models.Student;

import java.util.ArrayList;

public class UniversityManagement {
    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();
        Student s1 = new Student("Abul Kalam","abul.kalam@university.edu","Computer Science",60);
        Student s2 = new Student("Abdul Jabbar","abdul.jabbar@university.edu","History",30);
        Faculty f1 = new Faculty("Sohel Khan","sohel.khan@university.edu","Math",75000);

        people.add(s1);
        people.add(s2);
        people.add(f1);

        for(Person person : people){
            System.out.println("ID: " + person.getID() + "\nName: " + person.getName());
            if(person instanceof Student){
                Student student = (Student) person;
                System.out.println(student.toString());
            }

            if(person instanceof Faculty faculty){
                System.out.println(person);
                faculty.assignCourse("Probability and Statistics");
            }

            System.out.println("--------------------------------------------------");

        }

    }
}
