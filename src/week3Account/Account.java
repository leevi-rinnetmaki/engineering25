package week3Account;

public class Account {
    double money;

    public Account(){
        money = 0;
    }

    public void deposit(double money){
        if(money > 0) this.money += money;
    }

    public double withdraw(double money){
        if (this.money >= money && money > 0) {
            this.money -= money;
            return money;
        }else{
            return 0;
        }
    }

    public double getBalance(){
        return this.money;
    }
}
