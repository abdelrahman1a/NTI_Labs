package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

//            Address address = new Address("Cairo", "15 May Corniche");
//            Student student = new Student("Abdelrahman Ebraheem", address);

            Addressm address2 = new Addressm("Cairo", "15 May Corniche");
            Addressm address3 = new Addressm("Cairo2", "15 May Corniche2");

            Studentp s = new Studentp("Aboda AA");
            s.addAddress(address2);
            s.addAddress(address3);

            session.persist(s);
            tx.commit();

            System.out.println("Saved: " + s.toString());

        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }
}