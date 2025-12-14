package com.model;

public class student {
	
	private int rollno;
	private String name;
	private String city;
	private double percentage;
	private addresses address;
	public addresses getAddress() {
		return address;
	}
	public void setAddress(addresses address) {
		this.address = address;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	
	@Override
	public String toString() {
		return "student [rollno=" + rollno + ", name=" + name + ", city=" + city + ", percentage=" + percentage
				+ ", address=" + address + ", getAddress()=" + getAddress() + ", getRollno()=" + getRollno()
				+ ", getName()=" + getName() + ", getCity()=" + getCity() + ", getPercentage()=" + getPercentage()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public double getPercentage() {
		return percentage;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	
	

}
