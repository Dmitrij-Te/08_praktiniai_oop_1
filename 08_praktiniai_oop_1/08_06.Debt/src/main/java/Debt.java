public class Debt {
    private double balance;
    private double instanceRate;

    public Debt(double initialRate,double initialInterestRate){
        this.balance = initialRate;
        this.instanceRate = initialInterestRate;
    }

    public void printBalance(){
        System.out.println(balance);
    }

    public void waitOneYear(){
        this.balance = this.balance * this.instanceRate;
    }
}
