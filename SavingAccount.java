public class SavingAccount extends BankAccount{
    private double interestRate;
    private double minBalance;
  SavingAccount(String accountNo,String holderName,double balance ,double interestRate,double minBalance){
    super(accountNo,holderName,balance);
    this.interestRate=interestRate;
    this.minBalance=minBalance;
  }
 public void withDraw(double amount){
    if(getBalance()-amount>=minBalance){
       super.withDraw(amount);
    }
    else
        System.out.println("Not enough balance");
            
    }
     public double calculateInterest() {
        return getBalance() * interestRate;
    }
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minBalance);
    }
    }
 

