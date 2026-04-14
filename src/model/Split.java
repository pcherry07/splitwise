package model;

public class Split {
	
	public Split(User user, double amount) {
		super();
		this.user = user;
		this.amount = amount;
	}
	public User getUser() {
		return user;
	}
	public double getAmount() {
		return amount;
	}
	private final User user;
	private final  double amount;

}
