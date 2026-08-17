package Inheritance.Standrad;

public class Employee
{
    private final int minAge = 24;
    private final String name;

    public Employee(String name){
        this.name = name;
    }

    //...
    public void work(){
        System.out.println("Employee works");
    }
    public void work(int countOfHours){

    }
}
