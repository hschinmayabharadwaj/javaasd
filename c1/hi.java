package org.actframework.archetype_quickstart;

import java.io.InputStreamReader;
import com.google.gson.Gson;

public class hi {

    public static void main(String[] args) {

        InputStreamReader reader = new InputStreamReader(
                hi.class.getClassLoader().getResourceAsStream("data.json")
        );

        Gson gson = new Gson();
        Student student = gson.fromJson(reader, Student.class);

        System.out.println(student.getFname());
        System.out.println(student.getAge());

    }
}