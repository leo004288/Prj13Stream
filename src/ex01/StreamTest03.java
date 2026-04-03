package ex01;

import java.util.Arrays;
import java.util.List;

public class StreamTest03 {

	public static void main(String[] args) {
		
//		Integer []    arr     = {1, 2, 3, 4, 5};
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		
		int           sum     = numbers.stream()
								.reduce(0, Integer::sum); // 정적매소드 
		                                                  // Integer::sum =  (a, b) -> a + b
		
		System.out.println(sum);
		
		
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
		
		int           sm     = numbers.stream()
								.reduce(0, (a, b) -> a + b);
		
		System.out.println(sm);
		
	} //

} //
