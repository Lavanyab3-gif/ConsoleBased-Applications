
package consolebased;

	import java.util.Scanner;

	public class ATMApplication implements AtmApp {

	    private Details d;

	    public ATMApplication(Details d) {
	        this.d = d;
	    }

	    @Override
	    public void deposite() {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter deposit amount: ");
	        double amount = sc.nextDouble();

	        if (amount > 0) {
	            d.setBalance(d.getBalance() + amount);
	            System.out.println("Deposit successful");
	            System.out.println("Balance: " + d.getBalance());
	        } else {
	            System.out.println("Invalid amount");
	        }
	    }

	    @Override
	    public void withDraw() {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter withdrawal amount: ");
	        double amount = sc.nextDouble();

	        if (amount > 0 && amount <= d.getBalance()) {
	            d.setBalance(d.getBalance() - amount);
	            System.out.println("Withdrawal successful");
	            System.out.println("Balance: " + d.getBalance());
	        } else {
	            System.out.println("Insufficient balance");
	        }
	    }

	    @Override
	    public void checkBalance() {
	        System.out.println("Name: " + d.getName());
	        System.out.println("Account Number: " + d.getAccNo());
	        System.out.println("Balance: " + d.getBalance());
	    }

	    @Override
	    public void changePin() {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter old PIN: ");
	        int oldPin = sc.nextInt();

	        if (oldPin == d.getPin()) {
	            System.out.print("Enter new PIN: ");
	            int newPin = sc.nextInt();

	            if (newPin >= 1000 && newPin <= 9999 && newPin != oldPin) {
	                d.setPin(newPin);
	                System.out.println("PIN changed successfully");
	            } else {
	                System.out.println("Invalid new PIN");
	            }
	        } else {
	            System.out.println("Incorrect PIN");
	        }
	    }
	}

