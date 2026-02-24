package com.hibernatePrc;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernatePrc.entities.User;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        Configuration cfg = new Configuration();
        
        cfg.configure("com/hibernatePrc/configs/hibernate.cfg.xml");
        
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        
//        User user1 = new User();
//        
//        user1.setName("thor");
//        user1.setAge(1500);
        
        try {
        	//INSERT
//        	session.save(user1);
//        	transaction.commit();
//        	System.out.println("INSERTED SUCCESSFULLY");
        	
        	//READ
//        	User user = session.get(User.class, 2L);
//        	
//        	System.out.println(user);
        	
        	
        	
        	
        }
        catch (Exception e) {
			// TODO: handle exception
        	transaction.rollback();
        	e.printStackTrace();
        	
		}
        
        
    }
}
