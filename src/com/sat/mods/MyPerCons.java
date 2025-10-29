package com.sat.mods;

public class MyPerCons {
	private String name;
	private String email;
	public MyPerCons(String a,String b) {
		this.name=a;
		this.email=b;
		var pera=new PersonA(this.name, this.email);
		System.out.println(pera.toString());
	}
}
