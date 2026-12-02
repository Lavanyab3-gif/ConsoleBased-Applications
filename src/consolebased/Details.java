package consolebased;

public class Details {

	private String name;
	private int accNo;
	private double balance;
	private int pin;

	Details() {

	}

	public Details(String name, int accNo, double balance, int pin) {
		super();
		this.name = name;
		this.accNo = accNo;
		this.balance = balance;
		this.pin = pin;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAccNo() {
		return accNo;
	}

	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

}
