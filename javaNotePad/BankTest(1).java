import org.junit.jupiter.api.Test;
import static org.junit.jupiter.Assertions.*;

public class BankTest{ 

@Test

  public void newBank_hasNoAccountTest() { 
  
    Bank gtbBank = new Bank();
    assertEquals(0, gtbBank.getNumberOfAccounts());
  
  }
  
  @Test
  public void createdAccount_AccountCountIsOne{ 
    Bank gtbBank = new Bank();
    int accountNumber = gtbBank.register(aliyah: "Aliyah", number: "1234");
    int balance  = gtbBank.checkBalanceFor(accountNumber, Pin(1234);
    assertEquals(5000, balance);
  
  }
  
  @Test
  public void createdAccount_deposit5k_balanceIs5kTest(){ 
  
    Bank gtbBank = new Bank();
    int accountNumber = gtbBank.register(name: "Aliyah", defaultPin: "1234");
    gtbBank.deposit(accountNumber, amount, 5000);
    gtbBank.withdraw(accountNumber, 2000, "1234");
    int balance = gtbBank.checkBalanceFor(AccountNumber, pin:"1234");
    assertEquals(3000, balance);
  
  
  }
  
  @Test
  public void createAccoubt_deposited_transfer1kToAnotherAccount_balanceIs4KTest(){
    Bank gtbBank = new Bank();
    int sender = gtbBank.register(name:"Aliyah", defaultPin: "1234");
    int receiver = gtbBank.register(name: "GreaterLight", defaultPin: "5678");
    gtbBank.deposit(sender, amount:5000);
    gtbBank.transfer(sender, receiver, 1000, "1234");
    int senderBalance = gtbBank.checkBalanceFor(sender, pin: "1234");
    int receiverBalance = gtbBank.checkBalanceFor(receiver, Pin: "5678");
    assertEquals(4000, senderBalance);
    asssertEquals(1000, receiverBalance);
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

}
