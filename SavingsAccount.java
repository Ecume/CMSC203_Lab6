
public class SavingsAccount extends BankAccount{
	private double rate = 0.025/12.0;
	private int savingsNumber = 0;
	private String accountNumber;

	/**standard constructor
	@param amount the beginning balance
	@param name the name of the owner*/
	public SavingsAccount (String name, double ammount) {
		super(name,ammount);
		this.accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	}
	
	/**copy constructor
	@param s SavingsAccount original object
	@param amount the beginning balance*/
	public SavingsAccount(SavingsAccount s, double ammount) {
		super(s, ammount);
		this.savingsNumber = s.savingsNumber + 1;
		this.accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	}
	
	/**deposits the interest for that moth
	*/
	public void postInterest(){
		super.deposit(super.getBalance()*rate);
	}
	/**overrides getter for the accountnumber from BankAccount
	*/
	@Override
	public String getAccountNumber() {
		return this.accountNumber;
	}
	
	
	

}
