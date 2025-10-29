package com.sat.cls;

import com.sat.inte.IFaceA;
import com.sat.inte.IFaceB;
import com.sat.inte.IFaceC;
import com.sat.inte.IFaceD;
import com.sat.inte.IFaceF;
import com.sat.inte.IFacePerson;
import com.sat.mods.MyPerCons;
import com.sat.mods.SampCls;
import com.sat.mods.TestCls;

public class MainClsA {
	public MainClsA() {
	}
	
	public MainClsA(String j) {
		System.out.println("The param passed to class is "+j);
	}
	
	public static void main(String[] args) {
		IFacePerson facPer=MyPerCons::new;
		facPer.retPer("Jainam Jain", "jainam@yahoo.com");
	}

	private static void garA() {
		IFaceA faca=MainClsA::greetMe;
		faca.myGreet();
		IFaceB facb=TestCls::greetMeNew;
		facb.myGreeta();
		MainClsA aa=new MainClsA();
		IFaceA facaa=aa::greetA;
		facaa.myGreet();
		TestCls cls=new TestCls();
		IFaceC fc=cls::myRetRoot;
		System.out.println(fc.retRoot(2));
		IFaceD facd=SampCls::new;
		facd.retSamp("Satish here how are you");
		IFaceF facf=MainClsA::new;
		facf.retCls("Hai there from south");
	}
	
	public static void greetMe() {
		System.out.println("Welcome to method references");
	}
	
	public void greetA() {
		System.out.println("Non static method getting called");
	}
}
