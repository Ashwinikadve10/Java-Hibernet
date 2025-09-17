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
			
			/*
			Employee e1=new Employee(101,"Ajay",8000);
			Employee e2=new Employee(102,"Vijay",7000);
			Employee e3=new Employee(103,"Paresh",5000);
			Employee e4=new Employee(104,"Ramesh",7000);
			Employee e5=new Employee(105,"Somnath",8000);
			Employee e6=new Employee(106,"Roshani",9000);
			
			
			s.save(e1);
			s.save(e2);
			s.save(e3);
			s.save(e4);
			s.save(e5);
			s.save(e6);
			t.commit();
			*/
			
//			Select data from database
			/*
			Employee e=(Employee)s.get(Employee.class,106);
			System.out.println(e);
			
			Employee ee=(Employee)s.load(Employee.class,103);
			System.out.println(ee);
			*/
//     		Update data from database
			
			
			/*
			Employee e=(Employee)s.get(Employee.class,102);
			e.setName("Ratan Tata");
			e.setSalary(9999);
			s.update(e);
			t.commit();
			*/
//			Merge Query
			
			/*Employee e=(Employee)s.get(Employee.class, 104);
			e.setName("Rajesh");
			s.merge(e);
			t.commit();*/
			
			/*Employee e=new Employee(107,"Ashwini",10000);
			s.saveOrUpdate(e);
			t.commit();*/
			
			Employee ee=(Employee)s.get(Employee.class,103);
			ee.setName("Geeta");
			ee.setSalary(14000);
			s.saveOrUpdate(ee);
			t.commit();
			System.out.println("done");
			
			}
			catch(Exception e)
			{
				System.out.println(e);
			}

	}

}
