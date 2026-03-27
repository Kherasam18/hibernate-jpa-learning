package com.sam.jpa.learning.util;

import com.sam.jpa.learning.entities.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	
	private static SessionFactory sessionFactory;
	
	static {
		
		try {
			
			if(sessionFactory == null) {
				
				sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();			
			
			}
		
		}
		
		catch (Exception e) {
			
			throw new RuntimeException("Error while creating session factory" + e.getMessage());
		
		}
		
	}
	
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	
}