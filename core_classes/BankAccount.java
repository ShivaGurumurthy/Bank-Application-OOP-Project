package core_classes;

public class BankAccount {
	private long accountNumber;
	private double balance;
	private boolean isFrozen;
	
	public BankAccount(long accountNumber, double balance, boolean isFrozen) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.isFrozen = isFrozen;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if(isFrozen) {
			System.out.println("Your account has been frozen. Deposit is not Allowed");
			return;
		}
		if(amount<=0) {
			System.out.println("Invalid Deposit Amount");
			return;
		}
		balance+=amount;
		System.out.println("Deposited amount: "+amount);
	}
	
	public void withdraw(double amount) {
		if(isFrozen) {
			System.out.println("Your account has been frozen. Withdrawal is not Allowed");
			return;
		}
		if(amount<=0) {
			System.out.println("Invalid withdrawal money");
			return;
		}
		if(amount > balance) {
			System.out.println("Insufficient Balance");
			return;
		}
		balance-=amount;
		System.out.println("Withdrawn amount: "+amount);
	}
	
	public void freezeAccount() {
		isFrozen=true;
		System.out.println("Your account has been frozen");
	}
	
	public void unfreezeAccount() {
		isFrozen=false;
		System.out.println("Your accout has been unfrozen");
	}    
}
