package com.mydata;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;
import org.hibernate.classic.Session;


public class Main {

	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try
		{
			Configuration c=new AnnotationConfiguration().configure();
			SessionFactory sf=c.buildSessionFactory();
			Session s=sf.openSession();
			Transaction t=s.beginTransaction();
			
			//HQL
			//Demo1 Select * from employee;
		//Query q=s.createSQLQuery("from Employee");
		//Query q=s.createQuery("from Employee as e");
	/*	Query q=s.createQuery("from Employee e");
		
			q.setFirstResult(0);
			q.setMaxResults(1);
			List<Employee> al=q.list();
			Iterator<Employee> it=al.iterator();
			while(it.hasNext())
			{
				System.out.println(it.next());//toString
			}
			
			*/
			//Demo2 Select * from employee where id=105
			/*
			System.out.println("Enter the id");
			int id=sc.nextInt();
			
			Query q=s.createQuery("from Employee where id>:x");
			q.setParameter("x", id);
			
			List<Employee> al=q.list();
			Iterator<Employee> it = al.iterator();
			while(it.hasNext())
			{
				System.out.println(it.next());//toString
			}
			*/
			/*
			//Demo3 select select name from employee where id=105;
			System.out.println("Enter the id");
			int id=sc.nextInt();
			
			Query q=s.createQuery("select name from Employee where id=:a");
			q.setParameter("a", id);
			List<Employee> al=q.list();
			Iterator<Employee> it = al.iterator();
			while(it.hasNext())
			{
				System.out.println(it.next());//toString
			}
			*/
			
			
			//Demo4 select * from employee order by salary
			/*
			Query q=s.createQuery("from Employee e order by salary desc");
			List<Employee> al=q.list();
			Iterator<Employee> it = al.iterator();
			while(it.hasNext())
			{
				System.out.println(it.next());//toString
			}
			*/
			//Demo5 update employee set salary=50000 where id=105;
			/*
			System.out.println("Enter the id and updated salary");
			int id=sc.nextInt();
			float sal=sc.nextFloat();
			
			Query q=s.createQuery("update Employee set salary=:ss where id=:ii");
			q.setParameter("ss", sal);
			q.setParameter("ii", id);
			int x=q.executeUpdate();
			System.out.println(x+" are updated");
			*/
			
			
			
			 //demo6 delete from employee where id=105;
			  System.out.println("Enter the id");
			  int id=sc.nextInt();
			  
			  Query q=s.createQuery("delete from Employee where id=:ii");
			  q.setParameter("ii",id);
			  int x=q.executeUpdate();
			  System.out.println(x+"are deleted");
			  t.commit();
			 
			}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
