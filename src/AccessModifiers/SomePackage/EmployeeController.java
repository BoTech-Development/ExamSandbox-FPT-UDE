package AccessModifiers.SomePackage;

public class EmployeeController
{
    public static void letTheEmployeeWork(Employee employeeWhichHasWorkToDo){
        if(employeeWhichHasWorkToDo instanceof HeadOfDepartment headOfDepartment){
            headOfDepartment.manageSubordinateEmployees();
        }else{
            employeeWhichHasWorkToDo.work();
        }
    }
}
