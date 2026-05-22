package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;

public class Program {

    public static void main(String[] args) {

        List<Person> myPerson = new ArrayList<>();

        myPerson.add(new Person("David","Goliath",4000));
        myPerson.add(new Person("Santan","Dave",27));
        myPerson.add(new Person("Christopher","Brown",37));
        myPerson.add(new Person("Wallace","Chirumiko",43));
        myPerson.add(new Person("Rafiloe","Phoolo",35));
        myPerson.add(new Person("Ed","Shereen",35));
        myPerson.add(new Person("Senzo","Vilakazi",37));
        myPerson.add(new Person("Jermaine","Cole",41));
        myPerson.add(new Person("Nsikayesizwe","Ngcobo",29));
        myPerson.add(new Person("Kendrick","Duckworth",38));
        
        for (Person person : myPerson) {

            System.out.println(person.getLastName()+ ", " + person.getFirstName() +  " (" + person.getAge() + "yrs).");
        }

    }

}
