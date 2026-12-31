package amrithatest;

import java.util.*;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.toList;

public class TransactionExamplewithOption {
	public static void main(String[] args) {

		Transaction transaction1 = new Transaction(12345, 260.50, new Date(), "grocery");
		Transaction transaction2 = new Transaction(12346, 250.75, new Date(), "grocery");
		Transaction transaction3 = new Transaction(12347, 270.30, new Date(), "grocery");
		//Transaction transaction4 = new Transaction(12348, 270.00, new Date(), "diary");

		Transaction[] tran = { transaction1, transaction2, transaction3 };

		List<Transaction> groceryTransaction = Arrays.asList(tran);
		if(groceryTransaction.stream()
				.allMatch(t -> t.getTransactionType() == Transaction.GROCERY))
		{
			groceryTransaction.stream().forEach(z->System.out.println("Values are"+z));
		}
		
}
}
