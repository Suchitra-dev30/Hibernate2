package com.project2.Hibernate2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.project1.Hibernate1.Product;


public class BankExceution {

	public static void main(String[] args) throws NumberFormatException, HibernateException, IOException {
	InputStreamReader isr=new InputStreamReader(System.in);
	BufferedReader br=new BufferedReader(isr);
	
	SessionFactory sf=HBConfig.getFactory();

	Scanner sc=new Scanner(System.in);
	System.out.println("click 1 to insert\nclick 2 to update\nclick 3 to delete\nclick 4 to fetch/retrieve");
	switch(Integer.parseInt(br.readLine())) {
	case 1 -> {
			System.out.println("Enter bank id:");
			Integer bid=Integer.parseInt(br.readLine());
			System.out.println("Enter bank name:");
			String bname=br.readLine();
			System.out.println("Enter bank Branch:");
			String bbranch=br.readLine();
			System.out.println("Enter bank Balance:");
			Double bbalance=Double.parseDouble(br.readLine());
			
			Bank b=new Bank(bid,bname,bbranch,bbalance);
			Session ses=sf.openSession();
			Transaction tx=ses.beginTransaction();
			ses.persist(b);
			tx.commit();
			ses.clear();
			sf.close();
			
	}
	case 2 -> {
		System.out.println("Enter bank id:");
		Integer bid=Integer.parseInt(br.readLine());
		System.out.println("Enter new bank name:");
		String bname=br.readLine();
		System.out.println("Enter new bank Branch:");
		String bbranch=br.readLine();
		System.out.println("Enter new bank Balance:");
		Double bbalance=Double.parseDouble(br.readLine());
		
		Bank b=new Bank(bid,bname,bbranch,bbalance);
		Session ses=sf.openSession();
		Transaction tx=ses.beginTransaction();
		ses.saveOrUpdate(b);
		tx.commit();
		ses.clear();
		sf.close();

		
	}
	case 3 -> {
		System.out.println("Enter bank id:");
		Integer bid=Integer.parseInt(br.readLine());
		System.out.println("Enter bank name:");
		String bname=br.readLine();
		System.out.println("Enter bank Branch:");
		String bbranch=br.readLine();
		System.out.println("Enter new bank Balance:");
		Double bbalance=Double.parseDouble(br.readLine());
		
		Bank b=new Bank(bid,bname,bbranch,bbalance);
		Session ses=sf.openSession();
		Transaction tx=ses.beginTransaction();
		ses.delete(b);
		tx.commit();
		ses.clear();
		sf.close();

		
	}
	case 4 -> {
		System.out.println("enter bank id");
		Integer bid=Integer.parseInt(br.readLine());
		
		Session ses=sf.openSession();
		Bank  b2=ses.get(Bank.class,bid);
		System.out.println(b2.getBid());
		System.out.println(b2.getbName());
		System.out.println(b2.getbBranch());
		System.out.println(b2.getbBalance());
		ses.clear();
		sf.close();
		
	}
	default -> {
		System.out.println("invalid input");
	}
	}
	
	}

}
