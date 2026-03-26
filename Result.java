public class Result {
    public static void main(String[] args){
         BankAccount b1=new BankAccount("184576", "aazma",4000);
         SavingAccount s1=new SavingAccount("12434", "Aazma", 1100, 0.03, 500);
         PremiumSavingsAccount p1=new PremiumSavingsAccount("003", "Aazma Arooj", 5000, 0.05, 1000, 100, 0.02);
         b1.displayInfo();
         s1.displayInfo();
         p1.displayInfo();
         p1.deposit(500);
        p1.withDraw(1000);
        p1.addRewardPoints(20);
        System.out.println("============Updated info==============");
         p1.displayInfo();
         p1.addRewardPoints(12);
        System.out.printf("\nBalance: %.2f%n", p1.getBalance());
        System.out.printf("Reward Points: %d%n", p1.getRewardPoints());
    }

}
