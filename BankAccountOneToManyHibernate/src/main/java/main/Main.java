package main;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import com.entity.Account;
import com.entity.Bank;
import com.util.Connection;

public class Main {

	public static void main(String[] args) {
		
		EntityManager em = Connection.getEntityManager();
		
		EntityTransaction et = em.getTransaction();

		 
//		 Account account = new Account();
//		 account.setAcno(1);
//		 account.setAcname("A");
//		 account.setAccType("SavingAccount");
//		 account.setBalance(2000.0);
//		 
//		 Account account2 = new Account();
//		 account2.setAcno(2);
//		 account2.setAcname("B");
//		 account2.setAccType("SavingAccount");
//		 account2.setBalance(3000.0);
//		 
//		 Bank bank = new Bank();
//		 bank.setIfsc("IC001");
//		 bank.setName("ICICI");
//		 bank.setBranch("Wakad");
//		 bank.setLocation("Pune");
//		 
//		 List list = new ArrayList();
//		 list.add(account);
//		 list.add(account2);
//		 
//		 bank.setAccount(list);
//		 
//		 et.begin();
//		 em.persist(bank);
//		 em.persist(account);
//		 em.persist(account2);
//		 et.commit();
		
		//read the data
		Bank res = em.find(Bank.class, "IC001");
		System.out.println(res);
		
		 Account res1 = em.find(Account.class, 1);
		 System.out.println(res1 );
		 
		List res3 = em.createQuery("select b from Account b").getResultList();
		System.out.println(res3);
		
		List res4 = em.createQuery("select b from Bank b").getResultList();
		System.out.println(res4);
		
		
		//update account
//		Account a = new Account();
//		a.setAcno(3);
//		a.setAcname("c");
//		a.setBalance(4000.0);
//		a.setAccType("SavingAccount");
//		Bank bank = em.find(Bank.class, "IC001");
//		
//		List<Account> li = bank.getAccount();
//		li.add(a);		
//		et.begin();
//		em.persist(a);
//		em.merge(bank);
//		et.commit();
		
		//delete account
		Bank bank = em.find(Bank.class, "IC001");
		List<Account> li = bank.getAccount();
		
		Account a = em.find(Account.class, 1);
		li.removeIf(i->i.getAcno()==1);
		bank.setAccount(li);
		
		et.begin();
		em.remove(a);
		em.merge(bank);
		et.commit();
	}

}