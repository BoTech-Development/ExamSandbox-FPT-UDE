package Inheritance.Abstract;

import Inheritance.Sealed.BankAccount;
import Inheritance.Standrad.Employee;

public abstract class SalaryPaymentService
{
    private int reserves;

    private SalaryPaymentService(int reserves) {
        this.reserves = reserves;
    }

    public void transferMoneyTo(BankAccount account, int amount){
        // Default implementation here
    }
    public abstract void paySalaryForEmployee(Employee employee); // Must be implemented by the class which extends this class.
}
