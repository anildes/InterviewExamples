package amrithatest;

import java.util.Arrays;

public class FlattenArraywithoutFlatmap {
	
	public static void main(String args[]) {
		String[][] dataArray = new String[][] { { "a", "b" }, { "c", "d" }, { "e", "f" }, { "g", "h" } };

		int totalLength = 0;

		for (String[] array : dataArray) {
			totalLength = array.length + totalLength;
			//diagnostics
			System.out.println(" inside totalLength" + totalLength);
		}

		String[] flatArray = new String[totalLength];
		int index = 0;

		for (String[] array : dataArray) {
			for (String s : array) {
				flatArray[index] = s;
				System.out.println(" inside "+index+" house value is "+flatArray[index]);
				index++;
			}
		}

		System.out.println(Arrays.toString(flatArray));

	}
}
