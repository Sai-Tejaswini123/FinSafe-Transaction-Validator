import java.util.ArrayList;
import java.util.Scanner;
class InsufficientFundsException extends Exception {
	public InsufficientFundsException(String message){
		super(message);
	}
}
class Account{
	private double balance;
	private String accountHolder;
	private ArrayList<Double>transactions;
	public Account(String name,double balance){
		this.accountHolder=name;
		this.balance=balance;
		transactions=new ArrayList<>();
	}
	public void deposit(double amount){
		balance+=amount;
		transactions.add(amount);
		if(transactions.size()>5){
			transactions.remove(0);
		}
		System.out.println("Amount deposited successfully!");
	}
	public void processTransaction(double amount)throws InsufficientFundsException{
		if(amount<0){
			throw new IllegalArgumentException("Invalid amount");
		}
		if(amount>balance){
			throw new InsufficientFundsException("Insufficient balance");
		}
		balance-=amount;
		transactions.add(-amount);
		if(transactions.size()>5){
			transactions.remove(0);
		}
		System.out.println("Transaction successful!");
	}
	public void printMiniStatement(){
		System.out.println("Last Transactions:");
		for(double t:transactions){
			System.out.println(t);
		}
	}
	public void showBalance(){
		System.out.println("Current balance:"+ balance);
	}
}
public class Main{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Account Holder Name:");
		String name=sc.nextLine();
		System.out.print("Enter Initial Balance:");
		double balance=sc.nextDouble();
		Account acc=new Account(name,balance);
		while(true){
			System.out.println("\n1. Deposit");
			System.out.println("2. Withdraw");
			System.out.println("3. View Transactions");
			System.out.println("4. Check Balance");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");
			int choice=sc.nextInt();
			try{
				if(choice==1){
					System.out.print("Enter amount: ");
					double amt=sc.nextDouble();
					acc.deposit(amt);
				}
				else if(choice==2){
					System.out.print("Enter amount: ");
					double amt=sc.nextDouble();
					acc.processTransaction(amt);
				}
				else if (choice==3){
					acc.printMiniStatement();
				}
				else if (choice==4){
					acc.showBalance();
				}
				else if (choice==5){
					System.out.println("Exiting...");
					break;
				}
				else{
					System.out.println("Invalid choice!");
				}
			}
			catch(InsufficientFundsException e){
				System.out.println(e.getMessage());
			}
			catch(IllegalArgumentException e){
				System.out.println(e.getMessage());
			}
		}
		sc.close();
	}
}


	
	
