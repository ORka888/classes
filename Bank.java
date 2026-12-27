public class Bank {
    private String bankName;
    private int bankCode;
    private BankAccount acc1;
    private BankAccount acc2;
    public Bank(String bankName, int bankCode)
    {
        this.bankName = bankName;
        this.bankCode = bankCode;
    }
    public void setAccounts(BankAccount a, BankAccount b)
    {
        this.acc1 = a;
        this.acc2 = b;
    }
    public double getTotalBalance()
    {
        return acc1.getBalance() + acc2.getBalance();
    }
    public String getBankInfo()
    {
        String s = "Bank info: \n" +
                "Bank name: " + this.bankName
                + "\n bank code: " + this.bankCode
                + "\n bank account 1: \n" + acc1.getAccountInfo()
                + "\n bank account 2: \n" + acc2.getAccountInfo();
        return s;
    }
    public String getBankName(){return bankName;}
}
