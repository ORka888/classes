public class BankAccount {
    private final int bankId;          // final - cannot change after creation
    private String ownerName;
    private double balance;            // changes only through money operations
    private boolean isActive;
    private static int nextId = 1000;
    private static int totalAccounts = 0;

    public BankAccount(String ownerName)
    {
        this(ownerName, 0);
    }
    public BankAccount(String ownerName, double initialBalance)
    {
        this.ownerName = ownerName;
        this.bankId = nextId;
        nextId++;
        if(initialBalance < 0)
            this.balance = 0;
        else
            this.balance = initialBalance;
        this.isActive = true;
        totalAccounts++;
    }
    public boolean deposit(double amount)
    {
        if(!this.isActive)
            return false;
        if(!isValidAmount(amount))
            return false;
        this.balance += amount;
        return true;
    }
    public boolean withdraw(double amount)
    {
        if(!this.isActive)
            return false;
        if(!isValidAmount(amount))
            return false;
        if(this.balance < amount)
            return false;
        this.balance -= amount;
        return true;
    }
    public boolean transferTo(BankAccount destination, double amount)
    {
        if(destination == null || destination == this)
            return false;
        // check everything BEFORE changing anything, so a failed transfer changes nothing
        if(!this.isActive || !destination.isActive)
            return false;
        if(!isValidAmount(amount) || this.balance < amount)
            return false;
        this.balance -= amount;
        destination.balance += amount;
        return true;
    }
    public boolean closeAccount()
    {
        if(this.isActive && this.balance == 0)
        {
           this.isActive = false;
           return true;
        }
        return false;
    }
    public String getAccountInfo()
    {
        String s = "Account info: \n" +
                "account id: " + this.bankId + "\n" +
                "owner name: " + this.ownerName + "\n" +
                "balance: " + this.balance + "\n" +
                "is active: " + this.isActive;
        return s;
    }
    public int getBankId(){return bankId;}
    public String getOwnerName(){return ownerName;}
    public boolean setOwnerName(String name)
    {
        if(name == null || name.equals(""))
            return false;
        this.ownerName = name;
        return true;
    }
    public double getBalance(){return balance;}
    public boolean isActive(){return isActive;}
    // no setActive / setBalance on purpose - status and balance change only through the operations above

    public static int getTotalAccounts(){return totalAccounts;}
    public static boolean isValidAmount(double amount)
    {
        return amount > 0;
    }
    public static int getNextAccountId(){return nextId;}
}
