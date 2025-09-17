package com.mydata;

import java.io.Serializable;

public class BSCStudent extends Student implements Serializable 
{
	private int per;
	private String subject;
	public BSCStudent(){}
	public BSCStudent(int roll, String name, String address, int per, String subject) {
		super(roll, name, address);
		this.per = per;
		this.subject = subject;
	}
	public int getPer() {
		return per;
	}
	public void setPer(int per) {
		this.per = per;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	@Override
	public String toString() {
		return "BSCStudent [per=" + per + ", subject=" + subject + "]";
	}
	
	

}
