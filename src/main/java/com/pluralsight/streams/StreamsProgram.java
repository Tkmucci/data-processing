package com.pluralsight.streams;

import com.pluralsight.Person;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class StreamsProgram {

    static private final Scanner userInput = new Scanner(System.in);

    public static void main(String[] args) {

        List<Person> list = new ArrayList<Person>();

        newList(list);

        System.out.println("Enter the name of the person you want to search for: ");
        String searchName = userInput.nextLine().trim();
        System.out.println("Searching for: " + searchName);

        List<Person> peopleFirstnames = list.stream()
                .filter(firstName -> firstName.getFirstName().toLowerCase().contains(searchName))
                .sorted(Comparator.comparing(Person::getFirstName))
                .toList();
                peopleFirstnames.forEach(System.out::println);

        System.out.println("\nNot collected into a list first: ");
        list.stream()
                .filter(person -> person.getFirstName().toLowerCase().contains(searchName))
                .sorted(Comparator.comparing(Person::getFirstName))
                .forEach(System.out::println);

    }

    public static void newList(List<Person> list) {
        list.add(new Person("David","Goliath",4000));
        list.add(new Person("Santan","Dave",27));
        list.add(new Person("Christopher","Brown",37));
        list.add(new Person("Wallace","Chirumiko",43));
        list.add(new Person("Refiloe","Phoolo",35));
        list.add(new Person("Ed","Sheeran",35));
        list.add(new Person("Senzo","Vilakazi",37));
        list.add(new Person("Jermaine","Cole",41));
        list.add(new Person("Nsikayesizwe","Ngcobo",29));
        list.add(new Person("Kendrick","Duckworth",38));
    }

}
