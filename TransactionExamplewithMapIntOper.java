package amrithatest;

import java.util.*;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.toList;

public class TransactionExamplewithMapIntOper {
	public static void main(String[] args) {

		Transaction transaction1 = new Transaction(12345, 260.50, new Date(), "grocery");
		Transaction transaction2 = new Transaction(12346, 250.75, new Date(), "grocery");
		Transaction transaction3 = new Transaction(12347, 270.30, new Date(), "grocery");
		Transaction transaction4 = new Transaction(12348, 270.00, new Date(), "diary");

		Transaction[] tran = { transaction1, transaction2, transaction3, transaction4 };

		List<Transaction> groceryTransaction = Arrays.asList(tran);
		
		List<Integer> sortedgroceryTransaction = groceryTransaction.stream()
				.filter(t -> t.getTransactionType() == Transaction.GROCERY)
				.sorted(comparing(Transaction::getAmount).reversed()).map(Transaction::getId) 
				.collect(toList());

		// Iterating and printing the sorted grocery transactions
		Iterator<Integer> groceryIterator = sortedgroceryTransaction.iterator();

		System.out.println("Size of List is " + sortedgroceryTransaction.size());
		while (groceryIterator.hasNext()) {
			System.out.println(groceryIterator.next());
		}
	}
}
