package amrithatest;


@FunctionalInterface 
interface StringFunction {
	  String run(String lambdaparamstr);
	  

	}

	public class firstLambdaExample {
	  public static void main(String[] args) {
		  
		  String mystring="hello";
		  
		  StringFunction stringFunction  = (lambdaparamstr)->lambdaparamstr +"!";
		  
		  printFormatted(mystring,stringFunction);

	   
	  }
	  public static void printFormatted(String  mystring, StringFunction stringFunction) {
		  
		  System.out.println(stringFunction.run(mystring));
	    
	  }
	}