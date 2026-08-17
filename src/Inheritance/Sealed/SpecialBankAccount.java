package Inheritance.Sealed;

public sealed class SpecialBankAccount extends BankAccount permits EmployeeBankAccount, VipBankAccount {
}
