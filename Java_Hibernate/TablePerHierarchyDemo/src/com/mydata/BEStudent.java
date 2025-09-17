package com.mydata;

import java.io.Serializable;

public class BEStudent extends Student implements Serializable 
{
	private String grade ;
	private String stream;
	
	public BEStudent(){}
	
	public BEStudent(int roll, String name, String address,String grade, String stream) {
		super(roll, name, address);
		this.grade = grade;
		this.stream = stream;
	}
	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getStream() {
		return stream;
	}

	public void setStream(String stream) {
		this.stream = stream;
	}

	public String toString()
	{
		return grade+" "+stream;
	}

}
