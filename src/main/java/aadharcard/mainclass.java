package aadharcard;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class mainclass {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction  et=em.getTransaction();
		
		persondetail p=new persondetail();
		 p.setName("logu");
		 p.setGender("male");
		 p.setPhone(808089571);
		 p.setAge(23);
		
		 
		 aadharno a=new aadharno();
		 a.setFathername("sekar");
		 a.setDob("01-01-2004");
		 a.setAddress("paramakudi");
		 a.setPincode(623707);
		 a.setPerson(p);
		 p.setAdharCard(a);
		 
		 et.begin();
		 em.persist(a);
		 em.persist(p);
		 et.commit();
		 System.out.println("Data succesfully updated");
	}
	
	

}
