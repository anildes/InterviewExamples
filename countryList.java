package amrithatest;

import java.util.ArrayList;
import java.util.List;

public class countryList {
	
	public static void main(String args[])
	{
	List<String> countryList= new ArrayList();
	countryList.add("India");
	countryList.add("United States");
	countryList.add("United Kingdom");
	countryList.add("Canada");
	countryList.add("Canada");
	
	countryList.stream().distinct().map((s)->s.toUpperCase()).forEach(i->{System.out.println("element from stream "+i);});
}
}