package comm;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class ProductUser {

	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgres");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
//		Product p = new Product(1,"Bottle",8.0,10);
//		et.begin();
//		em.persist(p);
//		et.commit();
		
	/*	System.out.println("Details of products whose price is greater than or equal to 20.0 ");
		Query query = em.createQuery("select p from Product p where p.price >= 20.0");
		List<Product> list= query.getResultList();
		list.forEach(i->System.out.println(i));
		
		//position parameter (?1)
		//select query
		Query q1 = em.createQuery("select p from Product p where p.price >= ?1 and p.quantity > ?2");
		q1.setParameter(1, 20.0);
		q1.setParameter(2, 20);
		List<Product> l1=q1.getResultList();//for select queries
		l1.forEach(i->System.out.println(i));
		
		//delete query
		et.begin();
		Query q2 = em.createQuery("delete from Product p where p.price>=?1");
		q2.setParameter(1, 20.0);
		System.out.println(q2.executeUpdate());//for delete query
		et.commit();
		
		//update query
		et.begin();
		Query q3 = em.createQuery("update Product p set p.price=?1 where p.id=?2");
		q3.setParameter(1, 12.0);
		q3.setParameter(2, 4);
		System.out.println(q3.executeUpdate());//for update query
		et.commit();
	*/
		
		
		//variable parameter
		//select query
		Query q4 = em.createQuery("select p from Product p where p.price >= :prodPrice ");
		q4.setParameter("prodPrice",10.0 );
		List<Product> l2 = q4.getResultList();
		l2.forEach(i->System.out.println(i));
		
		//update query
		//update query
		et.begin();
		Query q3 = em.createQuery("update Product p set p.price=:pPrice where p.id=:pId");
		q3.setParameter("pPrice", 12.0);
		q3.setParameter("pId", 4);
		System.out.println(q3.executeUpdate());//for update query
		et.commit();
	}
}
