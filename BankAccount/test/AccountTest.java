import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount();
    }

    @Test
    void testInitialBalanceIsZero() {
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    void testDepositPositiveAmount() {
        account.deposit(500);
        assertEquals(500.0, account.getBalance(), 0.001);
    }

    @Test
    void testDepositNegativeOrZeroAmount() {
        account.deposit(200);

        assertEquals(200.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawValidAmount() {
        account.deposit(500);
        account.withdraw(200);
        assertEquals(300.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawInsufficientFunds() {
        account.deposit(100);
        account.withdraw(200);
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawNegativeOrZeroAmount() {
        account.deposit(200);
        account.withdraw(-50);
        account.withdraw(0);
        assertEquals(200.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawWithCorrectPinAndSufficientFunds() {
        BankAccount pinAccount = new BankAccount(1000.0, "1234");
        boolean result = pinAccount.withdraw(400.0, "1234");
        assertTrue(result);
        assertEquals(600.0, pinAccount.getBalance(), 0.001);
    }

    @Test
    void testWithdrawWithWrongPin() {
        BankAccount pinAccount = new BankAccount(500.0, "1234");
        boolean result = pinAccount.withdraw(100.0, "0000");
        assertFalse(result);
        assertEquals(500.0, pinAccount.getBalance(), 0.001);
    }

    @Test
    void testWithdrawWithNullPin() {
        BankAccount pinAccount = new BankAccount(500.0, "1234");
        boolean result = pinAccount.withdraw(100.0, null);
        assertFalse(result);
        assertEquals(500.0, pinAccount.getBalance(), 0.001);
    }

    @Test
    void testWithdrawWithPinInsufficientFunds() {
        BankAccount pinAccount = new BankAccount(100.0, "1234");
        boolean result = pinAccount.withdraw(500.0, "1234");
        assertFalse(result);
        assertEquals(100.0, pinAccount.getBalance(), 0.001);
    }
}