package amrithatest;
import java.util.*;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.toList;



public class TransactionExample {
    public static void main(String[] args) {

        Transaction transaction1 = new Transaction("TX12345", 260.50, new Date(), "grocery");
        Transaction transaction2 = new Transaction("TX12346", 250.75, new Date(), "grocery");
        Transaction transaction3 = new Transaction("TX12347", 270.30, new Date(), "grocery");
        Transaction transaction4 = new Transaction("TX12348", 270.00, new Date(), "diary");

        Transaction[] tran = {transaction1, transaction2, transaction3, transaction4};

        List<Transaction> groceryTransaction = Arrays.asList(tran);
        
        List<Transaction> sortedgroceryTransaction= groceryTransaction.parallelStream()
                .filter(t -> t.getTransactionType()==Transaction.GROCERY) 
                .sorted(comparing(Transaction::getAmount).reversed())  // Sort by amount in descending order
                .collect(toList());


		
		  // Filtering only grocery transactions 
        
			/*
			 * for (Transaction t : tran) { if
			 * (t.getTransactionType().equals(Transaction.GROCERY)) {
			 * groceryTransaction.add(t); } }
			 * 
			 * 
			 * 
			 * Collections.sort(groceryTransaction, new Comparator<Transaction>() {
			 * 
			 * @Override public int compare(Transaction t1, Transaction t2) { return
			 * Double.compare(t2.getAmount(), t1.getAmount()); // Sorting in descending
			 * order } });
			 */
		 
		 
        // Iterating and printing the sorted grocery transactions
        Iterator<Transaction> groceryIterator = sortedgroceryTransaction.iterator();

        System.out.println("Size of List is " + sortedgroceryTransaction.size());
        while (groceryIterator.hasNext()) {
            System.out.println(groceryIterator.next());
        }
    }
}
