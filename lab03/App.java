

package SE411construction;
import java.util.*;
public class App {

	
	public static void main(String[] args) {
		
		String [] names = {"Ali" , "Nourah" , "Nawal"}; 
		PrintableList<String> stringlist = new PrintableList<>(names);
		stringlist.printItems();
		
		Integer[] numbers = {1,2,3,4};
		
		PrintableList<Integer> intlist = new PrintableList<>(numbers);
		intlist.printItems();

		
		NumberBox<Integer> intBox = new NumberBox<>();

		intBox.setItem(10);

		NumberBox<Double> doubleBox = new NumberBox<>();

		doubleBox.setItem(5.5);

		System.out.println(intBox.add(doubleBox));
		
		List<String> words = List.of("A", "B", "C");

		printList(words);

		List<Integer> nums = List.of(1, 2, 3);

		System.out.println(sumNumbers(nums));
	}
	
	
	public static void printList(List<?> list) {

	    for (Object item : list) {

	        System.out.println(item);

	    }
	    		
	    

	}
	
	public static double sumNumbers(List<? extends Number> list) {

	    double sum = 0;

	    for (Number n : list) {

	        sum += n.doubleValue();

	    }

	    return sum;

	}
		
	}


