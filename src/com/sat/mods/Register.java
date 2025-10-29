package com.sat.mods;

public class Register {
	public Register(int id, String name, String mobile, String desig) {
		super();
		this.id = id;
		this.name = name;
		this.mobile = mobile;
		this.desig = desig;
	}
	
	@Override
	public String toString() {
		return "Register [id=" + id + ", name=" + name + ", mobile=" + mobile + ", desig=" + desig + "]";
	}
	
	private int id;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getDesig() {
		return desig;
	}
	public void setDesig(String desig) {
		this.desig = desig;
	}
	private String name;
	private String mobile;
	private String desig;
}
