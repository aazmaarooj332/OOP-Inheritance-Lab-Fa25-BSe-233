public class PremiumSavingsAccount extends SavingAccount {
    private int rewardPoints;
    private double bonusRate;
PremiumSavingsAccount(String accountNo,String holderName,double balance ,double interestRate,double minBalance,int rewardPoints,double bonusRate){
    super(accountNo, holderName, balance, interestRate, minBalance);
    this.rewardPoints=rewardPoints;
    this.bonusRate=bonusRate;
}
public void displayInfo() {
        super.displayInfo();
        System.out.println("Reward Points: " + rewardPoints);
        System.out.println("Bonus Rate: " + bonusRate);
    }
    public double calculateInterest() {
        double baseInterest = super.calculateInterest();
        return baseInterest + (getBalance() * bonusRate);
    }
    public int getRewardPoints() {
        return rewardPoints;
    }
    public void addRewardPoints(int points) {
        this.rewardPoints += points;
        System.out.println("Added Reward Points: " + points);
    }
}
 