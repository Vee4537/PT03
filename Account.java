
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


public boolean hasSufficientFunds(double amount)
{
    return balance >= amount;
}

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
        
 }


