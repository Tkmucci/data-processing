package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {

    static private final Scanner userInput = new Scanner(System.in);
    public static void main(String[] args) {

        List<Person> myPerson = new ArrayList<>();
        List<Person> match = new ArrayList<>();

        myPerson.add(new Person("David","Goliath",4000));
        myPerson.add(new Person("Santan","Dave",27));
        myPerson.add(new Person("Christopher","Brown",37));
        myPerson.add(new Person("Wallace","Chirumiko",43));
        myPerson.add(new Person("Refiloe","Phoolo",35));
        myPerson.add(new Person("Ed","Sheeran",35));
        myPerson.add(new Person("Senzo","Vilakazi",37));
        myPerson.add(new Person("Jermaine","Cole",41));
        myPerson.add(new Person("Nsikayesizwe","Ngcobo",29));
        myPerson.add(new Person("Kendrick","Duckworth",38));

        System.out.print("Who are you looking for?: ");
        String search = userInput.nextLine().trim();
        System.out.println("Searching for: " + search);

        int count = 0;
        int totalAge = 0;
        int oldest = myPerson.get(0).getAge();
        int youngest = myPerson.get(0).getAge();


        for (Person person : myPerson) {

            if (person.getFirstName().toLowerCase().contains(search) || person.getLastName().toLowerCase().contains(search) ) {

                match.add(person);
            }

            count++;
            totalAge += person.getAge();

            //find oldest
            if (person.getAge() > oldest) {
                oldest = person.getAge();
            }

            //find youngest
            if (person.getAge() < youngest) {
                youngest = person.getAge();
            }
        }

        double averageAge = (double) totalAge / count;

        if (match.isEmpty()){

            System.out.println("⚠️:No person found");
        }
        else {

//            System.out.println("\nmatches: " + match.size() + " person(s) found:");
//            for (Person personMatch : match) {
//
//                System.out.println(personMatch.getLastName() + ", " + personMatch.getFirstName() + " (" + personMatch.getAge() + "yrs).");
//
//                System.out.println("\nPrinted using lambda function: ");
//
//            }

            System.out.println("\nPrinted using lambda function: ");
            match.forEach(System.out::println);
        }

        System.out.println("\nThe youngest age is: " + youngest);
        System.out.println("The oldest age is: " + oldest);
        System.out.printf("Average age of all people in the original list: %.2f%n", averageAge);

        List<String> people = new ArrayList<String>();

        people.add("David");
        people.add("Santan");
        people.add("Christopher");
        people.add("Wallace");
        people.add("Refiloe");
        people.add("Ed");
        people.add("Senzo");
        people.add("Jermaine");
        people.add("Nsikayesizwe");
        people.add("Kendrick");

        System.out.println("\nPeople: ");
        people.forEach(System.out::println);

    }

}
