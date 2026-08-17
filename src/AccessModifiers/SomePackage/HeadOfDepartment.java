package AccessModifiers.SomePackage;

public class HeadOfDepartment extends Employee
{
    public HeadOfDepartment(String firstName, String lastName) {
        IO.println("Creating HeadOfDepartment...");
        super(firstName, lastName);
        IO.println("HeadOfDepartment created!");
    }
    public void manageSubordinateEmployees(){
        IO.println("I manage my employees of this department");

    }
}
