package com.mydata;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;
import org.hibernate.classic.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.cfg.Configuration;


public class Test {

	public static void main(String[] args) {
		try{
			Configuration c=new AnnotationConfiguration().configure();
			SessionFactory sf=c.buildSessionFactory();
			Session s=sf.openSession();
			Transaction t=s.beginTransaction();
			Criteria cc=s.createCriteria(Employee.class);
			cc.add(Restrictions.gt("salary", 1000.0F));
			cc.addOrder(Order.desc("name"));
			List<Employee>al= cc.list();
			Iterator<Employee>it=al.iterator();
			while(it.hasNext())
			{
				System.out.println(it.next());
			}
		}catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
