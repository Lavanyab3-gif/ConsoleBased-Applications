package consolebased;

import java.util.Scanner;

public class Controller {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		//Arrays...
		Details[] users = new Details[4];

		users[0] = new Details("Lavanya", 1234566, 10000, 9122);
		users[1] = new Details("Supraja", 1234567, 15000, 7404);
		users[2] = new Details("Pujitha", 1234568, 20000, 6092);
		users[3] = new Details("Durga Bhavani",1234569,25000,8336);

		
		System.out.println("***** ATM USERS *****");

		for (int i = 0; i < users.length; i++) {
			System.out.println((i + 1) + ". " + users[i].getName());
		}

		
		System.out.print("Select customer: ");
		int choice = sc.nextInt();

		if (choice >= 1 && choice <= users.length) {

			Details customer = users[choice - 1];

			ATMApplication atm = new ATMApplication(customer);

			// PIN verification
			int attempts = 0;
			boolean login = false;

			while (attempts < 3) {

				System.out.print("Enter PIN: ");
				int pin = sc.nextInt();

				if (pin == customer.getPin()) {
					login = true;
					System.out.println("Login successful!");
					break;
				} else {
					attempts++;
					System.out.println("Incorrect PIN");
				}
			}

			if (login) {

				int option;

				do {
					System.out.println(" ***** ATM MENU *****");
					System.out.println("1. Deposit");
					System.out.println("2. Withdraw");
					System.out.println("3. Check Balance");
					System.out.println("4. Change PIN");
					System.out.println("5. Exit");

					System.out.print("Enter choice: ");
					option = sc.nextInt();

					switch (option) {

					case 1:
						atm.deposite();
						break;

					case 2:
						atm.withDraw();
						break;

					case 3:
						atm.checkBalance();
						break;

					case 4:
						atm.changePin();
						break;

					case 5:
						System.out.println("Thank you! Visit Again...");
						break;

					default:
						System.out.println("Invalid choice");
					}

				} while (option != 5);

			} else {
				System.out.println("Account temporarily blocked due to incorrect PIN attempts.");
			}

		} else {
			System.out.println("Invalid customer selection");
		}

		
	}
}