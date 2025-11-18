
public class CheckingAccount extends BankAccount{
	public static final double FEE = 0.15;
	
	/**standard constructor
	@param name the owner of the account
	@param amount the beginning balance*/
	public CheckingAccount(String name, double ammount) {
		super(name, ammount);
		super.setAccountNumber(super.getAccountNumber() + "-10");
		
	}
	
	/**overriden withdraw method from BankAccount
	@param amount the beginning balance*/
	@Override
	public boolean withdraw(double amount)
	{
		amount += FEE;

		return super.withdraw(amount);
	}
	
	

	
	
	
	
	
	
}
