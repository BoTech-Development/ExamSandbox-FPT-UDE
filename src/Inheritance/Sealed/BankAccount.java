package Inheritance.Sealed;

public sealed class BankAccount permits NormalBankAccount, SpecialBankAccount {
}
