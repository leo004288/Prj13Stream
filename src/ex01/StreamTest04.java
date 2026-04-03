package ex01;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Person {
	private String name;
	private int    age;
	
	public Person (String name, int age) {
		this.name = name;
		this.age  = age;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
	
}

public class StreamTest04 {

	public static void main(String[] args) {
		
//		int[]
//		  -> IntStream       : Arrays.stream(arr)  int type의 Stream
//		  -> Stream<Integer> : .boxed()            int -> Integer  
//		  -> List<Integer>   : .toList()           
		
//		1) int []
	    int [] arr = {1,2,3,4,5};
	    
//	    2) int [] -> List<Integer>
	    List<Integer> list = Arrays.stream(arr)
	    		             .boxed()
	    		             .toList();  // stream list -> arraylist 변환
	    
	    System.out.println("원본 List:" + list);
	    
//	    3) 합계 계산
//	    mapToInt : Stream 안에 있는 내용을 하나씩 꺼내서 변경작업
//	 	Integer::intValue   : int <- Integer
//	    Integer.valueOf(30) : int -> Integer
	    int sum = list.stream()
	    		  .mapToInt(Integer::intValue)
	    		  .sum();
	    
	    System.out.println("합계 sum:" + sum);
	    
//	    4) filter 짝수만
	    List<Integer> evenList = list.stream()         
	    		                 .filter( n -> n%2 == 0 )
	    		                 .toList();
	    
	    System.out.println("짝수:" + evenList);
	    
//	    5) map : 모든 데이터 10배 변환
	    List<Integer> mappedList = list.stream()
	    		                   .map( n -> n*10)
	    		                   .toList(); 
	    
	    System.out.println("배열 10배:" + mappedList);
	    
//	    6) filter + map + sum
	    int result = list.stream()
	    			.filter( n -> n >= 3 )
	    			.map( n -> n * n )
	    			.mapToInt(Integer::intValue) // .mapToDouble(Integer::doubleValue)
//	    			.average()
//	     			.orElse(0.0);
	    			.sum();  
	    
	    System.out.println("최종결과:" + result);
	    
//	    7) for Each()
//	    Stream<String> stream = Stream.of("apple", "banana", "cherry", "durian");
	    String []    fruits    = {"banana","apple","durian","cherry","apple" };
	    List<String> fruitList = Arrays.asList(fruits);
	    fruitList.stream()
	    	.limit(2)    // 작업 개수 제한
	    	.distinct()  // 중복 제거
	    	.sorted()    // 정렬
	    	.forEach( fruit -> 
	    			System.out.print( fruit.toUpperCase() + " ")
	    			);
	    
//	    8) group
	    List<Person> people = Arrays.asList(
	    		new Person("John", 25),
	    		new Person("Jane", 30),
	    		new Person("Bob", 25),
	    		new Person("Alice", 30)
	    		);
	    System.out.println();
	    
	    Map<Integer, List<Person>> result2 = people.stream().collect
	    (Collectors.groupingBy(Person::getAge));
	    System.out.println(result2);
	    
	    
	} //

} //
