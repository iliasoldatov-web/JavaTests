package tests;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Fib {
	int k=0;
	
	public final static String sql ="""
			                        select * from v#s_req_contracts c
                                    where id in (select id from v#s_req_contracts cc
                                    where cc.request_num=c.request_num) 
                                    """; 
	
	public void nextFib(int cnt, BigDecimal i, BigDecimal j) {
		if(cnt>2500) return;
		System.out.println(cnt+" "+ j);
		BigDecimal k = i.add(j);
		
		nextFib(cnt+1, j, k);
		
		try {
			Integer iii = Integer.valueOf("rwerwer");
			
		}catch(NumberFormatException e) {
			System.out.println("error");
		}
	}
	
	Fib(){
		City c = new City();
		c.setName("Moscow");
		Address adr = new Address();
		adr.setCity(c);
		if(adr.getCity().equals("Protvino")) {
			System.out.println("Protvino");
		}
		
		Person p = new Person("person name",34);
		System.out.println(p.name() +" "+ p.old());
	}
	
	record Person(String name, int old) {
		
	}
	public class Address {
		City city;

		public City getCity() {
			return city;
		}

		public void setCity(City city) {
			this.city = city;
		}
		
	}
	
	public class City {
		String name;

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}
		
	}
	public static void main(String ... args) {
		//new Fib().nextFib(1,BigDecimal.ZERO,BigDecimal.ONE);
		//new Fib().fib();
		
			
		
		Integer []i = new Integer[] {1,2,3,4,5};
		Object [] o = new Object[10];
		o[0]=i[0];
		if(o[0] instanceof Integer) {
			System.out.println("Integer");
		}
		
		{
			int n=0;
			n++;
		}
		Fib f = new Fib();
		f.k=10;
		
		List<String> list = List.of("string1","string2","string3");
		for(String k:list) {
			System.out.println(k);
		}
		Map<String,Integer> m = Map.of("str1", 1 , "str2", 2);
		m.forEach(new BiConsumer<String,Integer>() {

			@Override
			public void accept(String t, Integer u) {
				// TODO Auto-generated method stub
				System.out.println(t+" "+u);
				
			}});
		
		list.forEach(System.out::println);
		
		int [] arr1 = new int[] {1,2,3,4,5};
		int [] arr2 = new int[] {1,2,3,5,5};
		System.out.println(Arrays.mismatch(arr1, arr2));
		
		var v = "  string   ".repeat(10);
		
		if(v instanceof String) {
			System.out.println("<"+v.strip()+">");
		}
		if(v.isEmpty()) {
			System.out.println("v is empty");
		}
		if(v.isBlank()) {
			System.out.println("v is blanck");
		}
		
		String str = "string";
		String a ="aaa";
		str = str.transform((s) -> {s +="111"; s+="222"+a; return s;});
		
		str = str.transform((s) -> {s +="111"; s+="222"+a; System.out.println(s);  return s;});
		System.out.println(str);
		Predicate<Integer> p = ii -> ii%2==0;
		System.out.println(p.test(4));
		System.out.println(p.test(3));
		
		List<Integer> evenNumbers = Stream.of(1, 2, 3, 4, 5, 6, 7, 8)
		           .filter(x -> x % 2==0)
		           .collect(Collectors.toList());
		System.out.println(evenNumbers);
		
		
		List<String> peopleGreetings = Stream.of("Elena", "John", "Alex", "Jim", "Sara")
		           .peek(x -> System.out.println("Hello " + x + " !!!"))
		           .collect(Collectors.toList());
		System.out.println(sql);
	}

	public void fib() {
		this.k=9;
		int cnt=1;
		BigDecimal i=BigDecimal.ONE;
		System.out.println(cnt+" "+ i);
		++cnt;
		BigDecimal j=i;
		System.out.println(cnt+" "+ j);
		for(int m = 0;m<150000;m++,cnt++) {
			BigDecimal next = i.add(j);
			System.out.println(cnt+" "+ next);
			i=j;
			j=next;
					
		}	
				
		
		
	}
	
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}

	public interface ifc {
		public int getInt();
		
		
		public static int getI() {
			return 7;
		}
		
		default int get() {
			return 9;
		}
	}
	@FunctionalInterface
	public interface Predicate<T>{
		boolean test(T t);
	}
}

