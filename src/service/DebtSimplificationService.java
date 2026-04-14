package service;

import java.util.*;

import model.Group;
import model.*;

public class DebtSimplificationService {

	public void simplifyDebts(Group group) {
		List<User> users = new ArrayList<>(group.getMembers());
		Map<User, BalanceSheet> sheets = group.getBalanceSheets();

		Map<User, Double> netBalance = new HashMap<>();

		for (User user : users) {
			double net = 0.0;
			Map<User, Double> balances = sheets.get(user).getBalances();
			for (double amount : balances.values()) {
				net += amount;
			}
			netBalance.put(user, net);
			sheets.get(user).clearBalances();

		}

		PriorityQueue<User> creditors = new PriorityQueue<>(
				(a, b) -> Double.compare(netBalance.get(b), netBalance.get(a)));

		PriorityQueue<User> debitors = new PriorityQueue<>(
				(a, b) -> Double.compare(netBalance.get(a), netBalance.get(b)));

		for (User user : users) {
			double net = netBalance.get(user);
			if (net > 0) {
				creditors.offer(user);
			} else {
				debitors.offer(user);
			}
		}

		while (!creditors.isEmpty() && !debitors.isEmpty()) {
			User creditor = creditors.poll();
			User debitor = debitors.poll();
			double creditAmount = netBalance.get(creditor);
			double debitAmount = netBalance.get(debitor);
			double settleAmount = Math.min(creditAmount, -debitAmount);

			sheets.get(creditor).addBalance(debitor, settleAmount);
			sheets.get(debitor).addBalance(creditor, -settleAmount);

			netBalance.put(creditor, creditAmount - settleAmount);
			netBalance.put(debitor, debitAmount - settleAmount);

			if (netBalance.get(creditor) > 0) {
				creditors.offer(creditor);
			}
			if (netBalance.get(debitor) < 0) {
				debitors.offer(debitor);
			}

		}

	}

}
