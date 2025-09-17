package com.mydata;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class Test {

	public static void main(String[] args) {
		try{
			Configuration c=new AnnotationConfiguration().configure();
			SessionFactory sf=c.buildSessionFactory();
			Session s=sf.openSession();
			Transaction t=s.beginTransaction();
			Student s1=new Student(101,"Ajay","Pune");
			BEStudent s2=new BEStudent(601,"jay","Delhi","A+","IT");
			BSCStudent s3=new BSCStudent(901,"Payal","Mumbai",89,"phy");
			s.save(s1);
			s.save(s2);
			s.save(s3);
			t.commit();
			System.out.println("done");
			
		}catch(Exception e)
		{ 
			System.out.println(e);
		}

	}

}
