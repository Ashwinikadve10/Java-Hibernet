package com.mydata;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;


public class Test {
	public static void main(String[] args)
	{
		try{
			Configuration c=new AnnotationConfiguration().configure();
			SessionFactory sf=c.buildSessionFactory();
			Session s=sf.openSession();
			Transaction t=s.beginTransaction();
			//Employee e1=new Employee(2,"ashwini","IT",56000);
			Employee e1=new Employee(3,"Vaibhavi","IT",56000);
			
			//s.update(e1);
			s.save(e1);
			t.commit();
			System.out.println("done");
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
