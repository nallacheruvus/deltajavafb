package com.sa.dbcls;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

import com.sat.inte.DbConsts;
import com.sat.mods.Register;

public class DbClassA implements DbConsts {
	public static void main(String[] args) {
		List<Register> lr=retRegs();
		lr.stream().limit(5).forEach(n->{
			System.out.println(n);
		});
		
		
		
		
	}

	private static void fifthQuery(List<Register> lr) {
		Predicate<Register> predb=(a)->{
			return a.getId()==1||a.getId()==3||a.getId()==5||a.getId()==7;
		};
		lr.stream().filter(predb).forEach(System.out::println);
	}

	//		select * from register where id>5;
	private static void fourQuery(List<Register> lr) {
		Predicate<Register> predreg=(a)->a.getId()>5;
		lr.stream().filter(predreg).forEach(System.out::println);
	}

	private static void thirdQuery(List<Register> lr) {
		
		Comparator<Register> myCompReg=(a,b)->b.getId()-a.getId();
//		lr.stream().sorted((a,b)->b.getId()-a.getId()).forEach(System.out::println);
		lr.stream().sorted(myCompReg).forEach(System.out::println);
	}

	//only name and desig from the tab
			//select name , desig from register
	private static void secQuery(List<Register> lr) {
		Function<Register, String> funrega=x->{
			return String.format("%s\t%s\n", x.getName(),x.getDesig());
		};
//		lr.stream().map(n->n.getName()+" "+n.getDesig()).forEach(System.out::println);
		lr.stream().map(funrega).forEach(System.out::println);
	}

	//select * from register
	private static void firstQuery(List<Register> lr) {
		lr.stream().forEach(System.out::println);
	}
	
	
	private static List<Register> retRegs(){
		List<Register> lir=new ArrayList<Register>();
		try {
			Class.forName(cname);
			Connection conn=DriverManager.getConnection(conna,uname,pass);
			Statement st=conn.createStatement();
			ResultSet rs=st.executeQuery("select * from register");
			while(rs.next()) {
				var reg=new Register(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4));
				lir.add(reg);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return lir;
	}
	
	
}
