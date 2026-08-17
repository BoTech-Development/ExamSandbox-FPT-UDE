package Inheritance.Interfaces;

public class ComparablePerson implements Comparable<ComparablePerson> {
    private final int age;
    public ComparablePerson(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    @Override
    public int compareTo(ComparablePerson other) {
        if(this.age < other.age) {
            return -1; // other is greater than this
        } else if(this.age > other.age) {
            return 1; // other is smaller than this
        }
        return 0; // Equal
    }
}
