package com.sa.ctr;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

import com.sat.inte.MyConsumer;
import com.sat.mods.LsPerCls;
import com.sat.mods.PersonA;

public class MnClsB {

	public static void main(String[] args) {
		LsPerCls cls=new LsPerCls();
		Arrays.asList(cls.retdobArrRand()).stream().forEach(n->{
			System.out.println("*".repeat(50));
			System.out.println(n);
			System.out.println("*".repeat(50));
		});
		
	}

	private static void methFb(LsPerCls cls) {
		List<Integer> lii=Arrays.asList(cls.retArrInts());
		lii.stream().forEach(System.out::println);
	}

	private static void methFa(LsPerCls cls) {
		//Converting array to a list
		List<String> lst= Arrays.asList(cls.retStrsa());
		Function<String, String> funa=(c)->(c.toUpperCase());
		lst.stream().forEach(n->System.out.println(funa.apply(n)));
	}

	private static void methH(LsPerCls cls) {
		Arrays.asList(cls.retByt()).stream().forEach(n->{
			System.out.println(n);
		});
		cls.retFls().stream().forEach(System.out::println);
	}

	private static void methG(LsPerCls cls) {
		cls.retBools().stream().forEach(MnClsB::charPrn);
	}
	
	private static void charPrn(Boolean c) {
		System.out.println(c);
	}
	

	private static void methF(LsPerCls cls) {
		cls.retChars().stream().forEach(n->System.out.println(n));
	}

	private static void methE(LsPerCls cls) {
		Consumer<String> conStr=(s)->{
			System.out.println(s.toUpperCase());
		};
		cls.retStrs().stream().forEach(conStr);
	}

	private static void methD(LsPerCls cls) {
		System.out.println("*".repeat(50));
		cls.retDobs().stream().forEach(new Consumer<Double>() {
			@Override
			public void accept(Double t) {
				System.out.println(t+" is the double coming from stream");
			}
		});
	}

	private static void methB(LsPerCls cls) {
		//Anonymous consumer
		Consumer<Integer> consb=new Consumer<Integer>() {
			@Override
			public void accept(Integer t) {
				System.out.println("The number is :"+t);
			}
		};
		cls.retLiInt().stream().forEach(consb);
	}

	private static void methA(LsPerCls cls) {
		List<PersonA> lip=cls.retPersA();
		Stream<PersonA> strp=lip.stream();
		MyConsumer consa=new MyConsumer();
		strp.forEach(consa);
//		strp.forEach(consa);
		System.out.println("*".repeat(50));
		lip.stream().forEach(consa);
	}

}
