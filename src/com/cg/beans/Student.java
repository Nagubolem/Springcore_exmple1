package com.cg.beans;

public class Student {
	private String name;
	private String address;
	private long mob_num;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getMob_num() {
		return mob_num;
	}
	public void setMob_num(long mob_num) {
		this.mob_num = mob_num;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", address=" + address + ", mob_num=" + mob_num + "]";
	}
	
	public void display() {
		System.out.println("Name is: "+name);
		System.out.println("Address is: "+address);
		System.out.println("Mobile No is: "+mob_num);
		
	}
	

}
