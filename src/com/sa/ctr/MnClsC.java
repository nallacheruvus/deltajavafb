package com.sa.ctr;

import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class MnClsC {

	public static void main(String[] args) {
		
	}

	private static void methFsss() {
		Function<String, String> funStr=(x)->x.toLowerCase()+" "+x.toUpperCase();
		String[] arr= {"Physics","Nuclear physics","Geo Physics","Nano Physics","Geodecy","Quantum Electro Dynamics","Mathematical Physics"};
		Arrays.asList(arr).stream().map(funStr).forEach(System.out::println);
		Function<String, Integer> funStra=x->x.length();
		System.out.println("*".repeat(50));
		Arrays.asList(arr).stream().map(funStra).forEach(System.out::println);
		List<Integer> lenStrs=Arrays.asList(arr).stream().map(funStra).collect(Collectors.toList());
		System.out.println(Arrays.toString(lenStrs.toArray()));
		Integer[][] arr3= {{1,2},{4,5},{7,8}};
		Arrays.asList(arr3).stream().forEach(n->{
			for(Integer a:n) {
				System.out.println(a);
			}
		});
	}

	private static void methFss() {
		Function<Integer, String> funa=(x)->{
			String fin=String.format("\nSqrt(%d)=%f\n", x,Math.sqrt(x));
//			return "Sqrt("+x+")="+Math.sqrt(x);
			return fin;
		};
		System.out.println(funa.apply(2));
	}

	private static void methFs() {
		Integer[] arr= {1,2,3,15,4,5,6,12,7,8,9,10,11,13,14};
//		Sublist of given list with predicate and mapping
		Predicate<Integer> predd=x->x%2==0;
		List<Integer> arrNew=Arrays.asList(arr).stream().filter(predd).collect(Collectors.toList());
		System.out.println(Arrays.toString(arrNew.toArray()));
		System.out.println(Arrays.asList(arr).stream().filter(predd.negate()).collect(Collectors.toList()));
		Predicate<Integer> prede=x->x%5==0;
		System.out.println(Arrays.asList(arr).stream().filter(prede).collect(Collectors.toList()));
		System.out.println(Arrays.asList(arr).stream().count());
		Comparator<Integer> compa=(x,y)->y-x;
		System.out.println("*".repeat(50));
		Arrays.asList(arr).stream().sorted(compa).forEach(System.out::println);
		System.out.println("*".repeat(50));
		Arrays.asList(arr).stream().sorted().forEach(System.out::println);
		List<String> lia=List.of("Physics","Nuclear physics","Geo Physics","Nano Physics","Geodecy","Quantum Electro Dynamics","Mathematical Physics");
		//convert a stream to an array
		System.out.println("*".repeat(50));
		Object[] arr2=lia.stream().toArray();
		for (Object object : arr2) {
			System.out.println(object);
		}
	}

	private static void methFe(Integer[] arr) {
		Predicate<Integer> predb=x->x%2==0;
		Function<Integer, String> funa=(x)->{
			String fin=String.format("*".repeat(50)+"\nSqrt(%d)=%f\n"+"*".repeat(50), x,Math.sqrt(x));
//			return "Sqrt("+x+")="+Math.sqrt(x);
			return fin;
		};
		Arrays.asList(arr).stream().filter(predb).map(funa).forEach(System.out::println);
	}

	private static void methFd(Integer[] arr) {
		Predicate<Integer> predb=x->x%2==0;
		Arrays.asList(arr).stream().filter(predb).forEach(System.out::println);
		//All nums which are odd
		System.out.println("*".repeat(50));
		Arrays.asList(arr).stream().filter(predb.negate()).forEach(System.out::println);
		//all nums whicha re divisible by five
		System.out.println("*".repeat(50));
		Predicate<Integer> predc=x->x%5==0;
		Arrays.asList(arr).stream().filter(predc).forEach(System.out::println);
		//opposite of the above
		System.out.println("*".repeat(50));
		Arrays.asList(arr).stream().filter(predc.negate()).forEach(System.out::println);
	}

	private static void methA(Integer[] arr) {
		Arrays.asList(arr).stream().map(n->"Number:"+n+"\nSqrt:"+Math.sqrt(n)).forEach(System.out::println);
		System.out.println("*".repeat(50));
		Predicate<Integer> preda=x->x>5;
		Arrays.asList(arr).stream().filter(preda).forEach(System.out::println);
	}

}