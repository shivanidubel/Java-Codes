package encapsulation;

import java.util.Scanner;
import java.util.Set;

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		System.out.println("Wlcome To BankApp");
		Scanner sc =new  Scanner(System.in);
		
		System.out.println("Enter Diposit Amount = ");
		int bal=sc.nextInt();
		
		Bank b=new Bank();
		
		b.setBalance(bal);
		
		System.out.println("Your Current balance = " +b.getBalance());
		
		System.out.println("Enter Withdrow Amount = ");
		int w=sc.nextInt();
		
	
		int upd_bal=b.getBalance()-w;
		
		System.out.println("Your Current balance = " +upd_bal);
		
	}

}

class Bank{
 private int balance;

public void setBalance(int bal) {
	balance = bal;
} 
public int getBalance() {
	return balance;
}
 
  }