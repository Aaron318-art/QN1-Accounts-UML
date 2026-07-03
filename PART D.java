// ==========================================
// 0. IMPORTS (Must be at the very top)
// ==========================================
import java.util.List;
import java.util.ArrayList;

// ==========================================
// 1. MAIN EXECUTION ENGINE (ENTRY POINT)
// ==========================================
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Compiling and Running Part D Code ---");
        
        // Create a customer instance
        Customer customer = new Customer("Jane Namubiru");
        
        // Add sample accounts to verify totalWorth implementation
        customer.addAccount(new ConcreteAccount("ACC-001", 150000.0));
        customer.addAccount(new ConcreteAccount("ACC-002", 250000.0));
        
        // Calculate and print total worth
        System.out.println("Customer Profile Name: Jane Namubiru");
        System.out.println("Calculated Total Worth: UGX " + customer.totalWorth());
    }
}

// ==========================================
// 2. DEPENDENCIES (Interface & Base Classes)
// ==========================================
interface Statement {
    String generateStatement();
}

abstract class Account implements Statement {
    protected String accountNo;
    protected double balance;

    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }

    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return this.balance;
    }

    @Override
    public String generateStatement() {
        return "Account: " + accountNo + " | Balance: " + balance;
    }
}

// Concrete account wrapper purely to test aggregation values
class ConcreteAccount extends Account {
    public ConcreteAccount(String accountNo, double opening) {
        super(accountNo, opening);
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

// ==========================================
// 3. PART D: THE CUSTOMER CLASS
// ==========================================
class Customer {
    private String name;
    private List<Account> accounts;

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account a) {
        if (a != null) {
            this.accounts.add(a);
        }
    }

    public double totalWorth() {
        double total = 0.0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }
        return total;
    }
}
