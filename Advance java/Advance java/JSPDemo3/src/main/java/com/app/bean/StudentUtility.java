
package com.app.bean;

import java.util.ArrayList;
import java.util.List;

public class StudentUtility {

    public static List<Student> getStudent() {

        List<Student> list = new ArrayList<Student>();

        list.add(new Student("Rahul", "Pawar", 18));
        list.add(new Student("Tanmay", "Pawar", 18));
        list.add(new Student("Piyush", "Pawar", 18));
        list.add(new Student("Gaurav", "Pawar", 18));

        return list;
    }
}
