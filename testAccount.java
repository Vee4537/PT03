//chauke mbuyelo
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class AccountTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class testAccount
{
    public static void main(String[] args)
    {
        Account acc1 = new Account("NWU-458392", 1500.75);

        System.out.println(acc1);

        acc1.deposit(500);
        System.out.println("After deposit: " + acc1.getBalance());

        boolean success = acc1.withdraw(300);

        if(success)
            System.out.println("Withdrawal successful");
        else
            System.out.println("Insufficient funds");

        System.out.println("Balance now: " + acc1.getBalance());

        System.out.println("Valid account number? " + acc1.isValidAccountNumber());


    }
}
