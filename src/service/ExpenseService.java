package service;
import java.util.*;

import enums.SplitType;
import factory.SplitStrategyFactory;
import model.Expense;
import model.Group;
import model.Split;
import model.User;
import strategy.SplitStrategy;

public class ExpenseService {
	  public ExpenseService(BalanceSheetService balanceSheetService) {
		super();
		this.balanceSheetService = balanceSheetService;
	}

	  private final BalanceSheetService balanceSheetService;
	  
    public void addExpense(Group group, String description, double amount, User paidBy,
                           List<User> participants, SplitType splitType, Map<User, Double> metadata) {

        SplitStrategy strategy = SplitStrategyFactory.getStrategy(splitType);
        List<Split> splits = strategy.split(amount, participants, metadata);
        Expense expense = new Expense(description, amount, paidBy, splits, splitType);
        group.addExpense(expense);

        balanceSheetService.updateBalances(group, paidBy, splits);
    }
}
