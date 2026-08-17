package Inheritance.Interfaces;

import java.util.ArrayList;
import java.util.Collections;

public class Main
{
    public static void main(String[] args)
    {
        ArrayList<ComparablePerson> persons = new ArrayList<ComparablePerson>();
        persons.add(new ComparablePerson(10));
        persons.add(new ComparablePerson(30));
        persons.add(new ComparablePerson(20));
        persons.add(new ComparablePerson(11));
        persons.add(new ComparablePerson(12));
        Collections.sort(persons);
        printPersons(persons);
    }
    public static void printPersons(ArrayList<ComparablePerson> persons){
        for(ComparablePerson person : persons){
            System.out.println(person.getAge());
        }
    }
}
