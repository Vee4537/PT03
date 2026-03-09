//45376158 mv chauke
/**
 * Write a description of class Account here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Account
{
    private String accountNumber;
    private double balance;
 
 // call the methods   
public Account(String accountNumber, double balance)
{
    this.accountNumber = accountNumber;
    this.balance = balance;
}
public void setAccNumber(String accountNumber)
{
    this.accountNumber = accountNumber;
}

public void setBalance(double balance)
{
    this.balance = balance;
}

public String getAccNumber()
{
    return accountNumber;
}

public double getBalance()
{
    return balance;
}

public void deposit(double amount)
{
    balance = balance + amount;
}

//c heck if the balance >= amoount 
public boolean hasSufficientFunds(double amount)
{
    return balance >= amount;
}
// check if the balance is substracted usinf if statement if not  return false
public boolean withdraw(double amount)
{
    if(hasSufficientFunds(amount))
    {
        balance = balance - amount;
        return true;
    }
    else
    {
       return false; 
    }
    }
   
public boolean isValidAccountNumber()
{
    return accountNumber.matches("[A-Z]{3}-\\d{6}");
}

public String toString()
{
    return "Account Number: " + accountNumber +
           "\nBalance: R" + balance;
}
}
 


