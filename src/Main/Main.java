package Main;

import java.util.List;

import enums.SplitType;
import model.*;
import repository.InMemoryGroupRepository;
import service.BalanceSheetService;
import service.DebtSimplificationService;
import service.ExpenseService;
import service.GroupService;

public class Main {

	public static void main(String[] args) {

		// users
		User Priyanshi = new User("u1", "Priyanshi");
		User Raji = new User("u2", "Raji");
		User Vashnu = new User("u3", "Vashnu");
		User Athav = new User("u4", "Athav");

		InMemoryGroupRepository repo = new InMemoryGroupRepository();
		BalanceSheetService balanceSheetService = new BalanceSheetService();
		ExpenseService expenseService = new ExpenseService(balanceSheetService);
		DebtSimplificationService simplificationService = new DebtSimplificationService();

		GroupService groupService = new GroupService(repo, expenseService, simplificationService);

		/* ---------- create groups ---------- */
		String goaGroupId = groupService.createGroup("Goa Trip", List.of(Priyanshi, Raji, Athav, Vashnu));
		
		/* ---------- add expenses ---------- */
		groupService.addExpense(goaGroupId, "Lunch Day-1", 100, Priyanshi, List.of(Priyanshi, Raji, Athav), SplitType.EQUAL, null);

		groupService.addExpense(goaGroupId, "Lunch Day-2", 100, Raji, List.of(Raji, Athav), SplitType.EQUAL, null);

		/* ---------- simplify & print ---------- */
		//groupService.simplifyDebts(goaGroupId);
		groupService.printBalances(goaGroupId);
	}
}
