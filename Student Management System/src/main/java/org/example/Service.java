package org.example;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

import static org.example.Main.sc;

public class Service {
    ArrayList<Student_Data> ls = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    private Student_Data findById(int id) {
        for (Student_Data s : ls) {
            if (s.std_id == id) {
                return s;
            }
        }
        return null;
    }

    public void add(int id , String name , float marks){
        Student_Data s = new Student_Data();
        s.std_id = id;
        s.std_name = name;
        s.std_Marks = marks;
        ls.add(s);
    }
    public void view(){
        if (ls.isEmpty()) {
            System.out.println("No students yet");
            return;
        }
        int count = 1;
        for(Student_Data s : ls){
                System.out.println("Student "+(count++)+" Details");
                System.out.println("Student Id : "+s.std_id);
                System.out.println("Student Name : "+s.std_name);
                System.out.println("Student Marks : "+s.std_Marks);
            }
    }
    public void search(int id){
        boolean found = false;
        for(Student_Data s : ls){
            if(s.std_id ==  id){
                System.out.println("Found");
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Not Found");
        }
    }
    public void delete(int id){
        boolean found = false;
        for(Student_Data s : ls){
            if(s.std_id == id){
                ls.remove(s);
                System.out.println("Delete SuccessFully");
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Not Found");
        }
    }
    public void updateName(int id, String name) {
        Student_Data s = findById(id);
        if (s == null) {
            System.out.println("Not Found");
            return;
        }
        s.std_name = name;
        System.out.println("Name Updated Successfully");
    }

    public void updateMarks(int id, float marks) {
        Student_Data s = findById(id);
        if (s == null) {
            System.out.println("Not Found");
            return;
        }
        s.std_Marks = marks;
        System.out.println("Marks Updated Successfully");
    }
}
