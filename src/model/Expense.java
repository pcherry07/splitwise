package model;

import java.util.*;

import enums.SplitType;

public class Expense {
	public Expense(String description, double amount, User paidBy, List<Split> splits, SplitType splitType) {
		super();
		this.description = description;
		this.amount = amount;
		this.paidBy = paidBy;
		this.splits = splits;
		this.splitType = splitType;
	}
	public String getDescription() {
		return description;
	}
	public double getAmount() {
		return amount;
	}
	public User getPaidBy() {
		return paidBy;
	}
	public List<Split> getSplits() {
		return splits;
	}
	public SplitType getSplitType() {
		return splitType;
	}
	private final String description;
    private final double amount;
    private final User paidBy;
    private final List<Split> splits;
    private final SplitType splitType;
}
