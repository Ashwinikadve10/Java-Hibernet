package com.mydata;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class Test {

	public static void main(String[] args) {
		try
		{
			Configuration c=new AnnotationConfiguration().configure();
			SessionFactory sf=c.buildSessionFactory();
			Session s=sf.openSession();
			Transaction t=s.beginTransaction();
			Product p=new Product();
			p.setEid(1200);
			p.setPname("Laptop");
			p.setCost(25000);
			p.setQuantity(12);
			s.save(p);
			t.commit();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
