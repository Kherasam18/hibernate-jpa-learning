package com.sam.jpa.learning;

import com.sam.jpa.learning.util.HibernateUtil;
import com.sam.jpa.learning.entities.*;
import org.hibernate.*;

public class App 
{
    public static void main( String[] args )
    {
        Student student = new Student();
        
        student.setName("Gautam");
        student.setCollege("Chitkara");
        student.setActive(true);
        student.setPhone("1234567890");
        student.setAbout("If you want, I can show you how to auto-generate constructors, toString(), equals/hashCode too — those are usually where people waste even more time.");
        student.setFatherName("Sam");

        Certificate certificateJava = new Certificate();
        certificateJava.setTitle("Java Developer");
        certificateJava.setLink("https://www.google.com");
        certificateJava.setAbout("This is a Java developer certificate");
        certificateJava.setStudent(student);

        Certificate certificatePy = new Certificate();
        certificatePy.setTitle("Python Developer");
        certificatePy.setLink("https://www.google.com");
        certificatePy.setAbout("This is a Python developer certificate");
        certificatePy.setStudent(student);

        Certificate certificateJS = new Certificate();
        certificateJS.setTitle("JS Developer");
        certificateJS.setLink("https://www.google.com");
        certificateJS.setAbout("This is a JS developer certificate");
        certificateJS.setStudent(student);

        student.getCertificates().add(certificateJava);
        student.getCertificates().add(certificateJS);
        student.getCertificates().add(certificatePy);
        
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        
        Session session = sessionFactory.openSession();
        
        Transaction transaction = null;
        
        try {
        	
        	transaction = session.beginTransaction();
        	
        	session.persist(student);
        	
        	transaction.commit();
        	
        	System.out.println("Student saved successfully");
        	
        }
        catch (Exception e) {
        	if(transaction != null) {
        		transaction.rollback();
        	}
        	else {
        		e.printStackTrace();
        	}
        	System.out.println(e.getMessage());
        }
        finally {
        	session.close();
        }
    }
}
