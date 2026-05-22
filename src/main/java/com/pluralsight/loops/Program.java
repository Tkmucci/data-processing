package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {

    static private Scanner userInput = new Scanner(System.in);
    public static void main(String[] args) {

        List<Person> myPerson = new ArrayList<>();
        List<Person> match = new ArrayList<>();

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

        System.out.println("Who are you looking for?: ");
        String search = userInput.nextLine().trim();
        System.out.println("Searching for: " + search);


        for (Person person : myPerson) {

            if (person.getFirstName().toLowerCase().contains(search) || person.getLastName().toLowerCase().contains(search) ) {

                match.add(person);
            }
        }


        if (match.isEmpty()){

            System.out.println("⚠️:No person found");
        }
        else {

            System.out.println("\nmatches: " + match.size() + " person(s) found:");
            for (Person personMatch : match) {

                System.out.println(personMatch.getLastName() + ", " + personMatch.getFirstName() + " (" + personMatch.getAge() + "yrs).");
            }
        }

    }

}
