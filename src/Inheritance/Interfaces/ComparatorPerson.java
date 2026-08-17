package Inheritance.Interfaces;

import java.util.Comparator;

public class ComparatorPerson implements Comparator<ComparablePerson> {
    @Override
    public int compare(ComparablePerson person1, ComparablePerson person2) {
        if(person1.getAge() < person2.getAge()) {
            return -1; // other is greater than this
        } else if(person1.getAge() > person2.getAge()) {
            return 1; // other is smaller than this
        }
        return 0;
    }
}
