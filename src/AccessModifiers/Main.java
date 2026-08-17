package AccessModifiers;

import AccessModifiers.SomePackage.Employee;
import AccessModifiers.SomePackage.EmployeeController;
import AccessModifiers.SomePackage.HeadOfDepartment;

public class Main
{
    public static void main(String[] args) {
        Employee employee = new HeadOfDepartment("Christian", "Schlensog");
        ((HeadOfDepartment) employee).manageSubordinateEmployees();
        employee.printAllPrimNumbersTo(10);
        employee.printAllPrimNumbersTo(new Integer(10));
        EmployeeController.letTheEmployeeWork(employee);

    }

    static class SmsSender{
        public void sendMessage(String message){
        }
        public boolean wasSendingSuccessfully(){return false;}
        public void retryToSend(){}
    }
}
