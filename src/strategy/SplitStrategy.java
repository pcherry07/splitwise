package strategy;

import java.util.List;
import java.util.Map;

import model.Split;
import model.User;

public interface SplitStrategy {
	
	 List<Split> split(double totalAmount, List<User> participants, Map<User, Double> metadata);

}
