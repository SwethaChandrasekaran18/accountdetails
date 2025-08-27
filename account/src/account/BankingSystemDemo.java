package account;


interface Transaction {
 void deposit(double amount);
 void withdraw(double amount);
}

class Account implements Transaction {
 String accountHolder;
 double balance;


 Account(String holder, double bal) {
     accountHolder = holder;
     balance = bal;
 }

 public void deposit(double amount) {
     balance = balance + amount;
     System.out.println(amount + " deposited. Current Balance: " + balance);
 }


 public void withdraw(double amount) {
     if (amount <= balance) {
         balance = balance - amount;
         System.out.println(amount + " withdrawn. Current Balance: " + balance);
     } else {
         System.out.println("Insufficient Balance!");
     }
 }


 void showDetails() {
     System.out.println("Account Holder: " + accountHolder);
     System.out.println("Balance: " + balance);
 }
}


public class BankingSystemDemo {
 public static void main(String[] args) {
   
     Account acc1 = new Account("Swetha", 1000);

    
     acc1.showDetails();

    
     acc1.deposit(500);
     acc1.withdraw(300);
     acc1.withdraw(1500); 
 }
}
