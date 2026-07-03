// ==========================================
// 1. MAIN EXECUTION ENGINE (ENTRY POINT)
// ==========================================
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Compiling and Running Part C Code ---");
        
        // Instantiate SavingsAccount
        SavingsAccount savings = new SavingsAccount("SAV-999", 50000.0, 10.0);
        System.out.println("Initial: " + savings.generateStatement());
        
        // Try to withdraw more than balance (Should fail)
        boolean status1 = savings.withdraw(60000.0);
        System.out.println("Withdraw UGX 60,000 status: " + status1);
        
        // Add interest (50,000 * 10% = 5,000 interest)
        savings.addInterest();
        System.out.println("After Interest: " + savings.generateStatement());
        
        // Instantiate CurrentAccount with an overdraft limit of 20,000
        CurrentAccount current = new CurrentAccount("CUR-888", 30000.0, 20000.0);
        System.out.println("\nInitial: " + current.generateStatement());
        
        // Withdraw down into overdraft (30,000 - 45,000 = -15,000, which is within the 20,000 limit)
        boolean status2 = current.withdraw(45000.0);
        System.out.println("Withdraw UGX 45,000 status: " + status2);
        System.out.println("After Overdraft Withdrawal: " + current.generateStatement());
    }
}

// ==========================================
// 2. INTERFACE DEFINITION
// ==========================================
interface Statement {
    String generateStatement();
}

// ==========================================
// 3. ABSTRACT BASE CLASS
// ==========================================
abstract class Account implements Statement {
    protected String accountNo;
    protected double balance;

    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return this.balance;
    }

    @Override
    public String generateStatement() {
        return "Account Number: " + accountNo + " | Current Balance: UGX " + balance;
    }
}

// ==========================================
// 4. SAVINGS ACCOUNT SUBCLASS
// ==========================================
class SavingsAccount extends Account {
    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || (this.balance - amount) < 0) {
            return false;
        }
        this.balance -= amount;
        return true;
    }

    public void addInterest() {
        double interest = this.balance * (this.rate / 100.0);
        this.balance += interest;
    }
}

// ==========================================
// 5. CURRENT ACCOUNT SUBCLASS
// ==========================================
class CurrentAccount extends Account {
    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft; 
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || (this.balance - amount) < -this.overdraft) {
            return false;
        }
        this.balance -= amount;
        return true;
    }
}