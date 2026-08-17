package AccessModifiers.SomePackage;

import java.util.Objects;

public class Employee
{
    public float salary;

    private final String firstName;
    private final String lastName;

    public Employee(String firstName, String lastName)
    {
        this.firstName = firstName;
        this.lastName = lastName;
        IO.println("Employee created");
    }
    public String getFirstName()
    {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    protected void work()
    {
        IO.println("Im working on sth.");
    }
    public void printAllPrimNumbersTo(Integer max){
        if(max.compareTo(0) == 0) return;
        for(int i = 0; i < max; i++){
            if(isPrime(i)){
                System.out.println(i);
            }
        }
    }
    private boolean isPrime(int number){
        if(number <= 1) return false;
        for(int i = 2; i * i <= number; i++){
            if(number % i == 0) return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof Employee employee)) return false;
        return this.getFirstName().equals(employee.getFirstName()) && this.getLastName().equals(employee.getLastName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getFirstName(), getLastName());
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
