package com.mydata;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class Test {
	public Static void main(String args[])
	{
		try{
			Configuration c=new AnnotationConfiguration().configure();
			SessionFactory sf=c.buildSessionFactory();
			Session s=sf.openSession();
			Transaction t=s.beginTransaction();
			
			Department d1=new Department();
			d1.setName("IT");
			
			List<String> a1=new ArrayList();
			a1.add("Ajay");
			a1.add("jay");
			a1.add("Vijay");
			a1.add("Ramesh");
			
			d1.setEmployees(a1);
	}

}
