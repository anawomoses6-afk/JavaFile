import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import BankAccount.Account;
import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    private Account account;

    @BeforeEach
    public void setUp() {
        account = new Account("12345", "Moses", "1234");
    }

    @Test
    public void testThatAccountCanBeCreated() {
        assertNotNull(account);
    }

    @Test
    public void testThatAccountHasCorrectAccountNumber() {
        assertEquals("12345", account.getAccountNumber());
    }

    @Test
    public void testThatAccountHasCorrectAccountHolderName() {
        assertEquals("Moses", account.getAccountHolderName());
    }

    @Test
    public void testThatAccountBalanceIsZeroWhenCreated() {
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountIsActiveWhenCreated() {
        assertTrue(account.isActive());
    }

    @Test
    public void testThatAccountCanDepositMoney() {
        boolean result = account.deposit(5000);

        assertTrue(result);
        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCannotDepositNegativeAmount() {
        boolean result = account.deposit(-5000);

        assertFalse(result);
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCannotDepositZero() {
        boolean result = account.deposit(0);

        assertFalse(result);
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCanWithdrawMoney() {
        account.deposit(10000);

        boolean result = account.withdraw(3000);

        assertTrue(result);
        assertEquals(7000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCannotWithdrawMoreThanBalance() {
        account.deposit(5000);

        boolean result = account.withdraw(7000);

        assertFalse(result);
        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountCannotWithdrawNegativeAmount() {
        account.deposit(5000);

        boolean result = account.withdraw(-2000);

        assertFalse(result);
        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatCorrectPasswordIsAccepted() {
        assertTrue(account.validatePassword("1234"));
    }

    @Test
    public void testThatIncorrectPasswordIsRejected() {
        assertFalse(account.validatePassword("9999"));
    }

    @Test
    public void testThatAccountCanChangePassword() {
        boolean result = account.changePassword("1234", "5678");

        assertTrue(result);
        assertTrue(account.validatePassword("5678"));
        assertFalse(account.validatePassword("1234"));
    }

    @Test
    public void testThatAccountCannotChangePasswordWithWrongOldPassword() {
        boolean result = account.changePassword("9999", "5678");

        assertFalse(result);
        assertTrue(account.validatePassword("1234"));
    }

    @Test
    public void testThatAccountCanBeDeactivated() {
        account.deactivateAccount();

        assertFalse(account.isActive());
    }

    @Test
    public void testThatAccountCanBeActivated() {
        account.deactivateAccount();

        account.activateAccount();

        assertTrue(account.isActive());
    }

    @Test
    public void testThatInactiveAccountCannotDepositMoney() {
        account.deactivateAccount();

        boolean result = account.deposit(5000);

        assertFalse(result);
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatInactiveAccountCannotWithdrawMoney() {
        account.deposit(5000);
        account.deactivateAccount();

        boolean result = account.withdraw(2000);

        assertFalse(result);
        assertEquals(5000.0, account.getBalance(), 0.001);
    }
}