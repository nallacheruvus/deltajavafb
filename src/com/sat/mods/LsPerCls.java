package com.sat.mods;

import java.util.ArrayList;
import java.util.List;

public class LsPerCls {
	public List<PersonA> retPersA() {
		List<PersonA> li = new ArrayList<PersonA>();
		String[] arr1 = { "Sunidhi", "Maitryi", "Sarada", "Sanju", "Abdul" };
		String[] arr2 = { "Sunidhi@yahoo.com", "Maitryi@yahoo.com", "Sarada@yahoo.com", "Sanju@yahoo.com",
				"Abdul@yahoo.com" };
		for (int i = 0; i < arr2.length; i++) {
			var per = new PersonA(arr1[i], arr2[i]);
			li.add(per);
		}
		return li;
	}
	
	
	public List<Integer> retLiInt(){
		return List.of(21, 22, 23,24,25,26,27,28,29,30);
	}
	
	public List<Double> retDobs(){
		return List.of(21.22222,32.33333,43.44444,54.55555,65.6666,76.77777,87.8888,98.999,22000.454545);
	}
	
	public List<String> retStrs(){
		return List.of("Picasso","Aryabhatta","Merssenne","Khalil Gibran","Kalidasa","Varahimihira");
	}
	
	public List<Character> retChars(){
		return List.of('a','e','i','o','u','p','e','t');
//		String aa="Satish is typing this at random";
	}
	
	public List<Boolean> retBools(){
		return List.of(true,true,false,false,true,false,true,true,true);
	}
	
	public byte[] retByt() {
		return "Satish is typing this at random".getBytes();
	}
	
	public List<Float> retFls(){
		return List.of(21.22222f,32.33333f,43.44444f,54.55555f,65.6666f,76.77777f,87.8888f,98.999f,22000.454545f);
	}
	
	public String[] retStrsa() {
		return new String[] {"Physics","Nuclear physics","Geo Physics","Nano Physics","Geodecy","Quantum Electro Dynamics","Mathematical Physics"};
	}
	
	public Double[] retdobArrRand() {
		Double[] arr=new Double[100];
		for (int i = 0; i < arr.length; i++) {
			Double a=Math.abs(Math.random()*10000000000000000.0);
			arr[i]=a;
		}
		return arr;
	}
	
	public Integer[] retArrInts() {
		return new Integer[]{1,2,3,4,5,6,7,8,9,10};
	}
	
}
