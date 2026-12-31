package amrithatest;

public class LetslearnAboutThreads {
   public void printName(LetslearnAboutThreads letslearnAboutThreads) {
	System.out.println("Thread Name: " + Thread.currentThread().getName());
	System.out.println("Thread Priority: " +Thread.currentThread().getPriority());	  
	System.out.println("Thread Lock"+Thread.holdsLock(letslearnAboutThreads));

   }	
   public static void main(String args[]) {
	   LetslearnAboutThreads l= new LetslearnAboutThreads();
   
   }
   
   LetslearnAboutThreads()
   {
	   this.printName(this);
   }
}