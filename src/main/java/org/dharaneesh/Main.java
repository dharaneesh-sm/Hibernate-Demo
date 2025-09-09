package org.dharaneesh;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Laptop l1 = new Laptop();
        l1.setId(1);
        l1.setBrand("Dell");
        l1.setModel("Inspiron 15");
        l1.setProcessor("Intel Core i7");
        l1.setRam(16);
        l1.setStorage(512);

        Laptop l2 = new Laptop();
        l2.setId(2);
        l2.setBrand("HP");
        l2.setModel("Pavilion x360");
        l2.setProcessor("AMD Ryzen 5");
        l2.setRam(8);
        l2.setStorage(256);

        Laptop l3 = new Laptop();
        l3.setId(3);
        l3.setBrand("Apple");
        l3.setModel("MacBook Air M2");
        l3.setProcessor("Apple M2 Chip");
        l3.setRam(8);
        l3.setStorage(512);

        Student s1 = new Student();
        s1.setsRollNo(101);
        s1.setsName("Dharaneesh");
        s1.setsAge(21);

        Student s2 = new Student();
        s2.setsRollNo(102);
        s2.setsName("Tony");
        s2.setsAge(50);

        s1.setLaptops(Arrays.asList(l1, l2));
        s2.setLaptops(Arrays.asList(l3));

        Configuration configuration = new Configuration();
        configuration.addAnnotatedClasses(org.dharaneesh.Student.class, org.dharaneesh.Laptop.class);
        configuration.configure();
        SessionFactory sessionFactory = configuration.buildSessionFactory();

//        SessionFactory sessionFactory = new Configuration().addAnnotatedClass(org.dharaneesh.Student.class).configure().buildSessionFactory();
        Session session = sessionFactory.openSession();

        //Transaction is only needed for Manipulation not for Fetching
        Transaction transaction = session.beginTransaction();

        //Fetch values from DB
//        Student stu = session.get(Student.class, 21);
//        stu.setsName("Tanush");

        //Save or Update the Values in DB
//        session.merge(stu);

        //Deletes the Object from DB
//        session.remove(stu);

        session.persist(l1);
        session.persist(l2);
        session.persist(l3);

        session.persist(s1);
        session.persist(s2);

//        Session session1 = sessionFactory.openSession();
        Student temp = session.get(Student.class, 101);
        System.out.println(temp);

        String brand = "Dell";
        Query query = session.createQuery("from Laptop where brand like ?1");
        query.setParameter(1,brand);
        List<Laptop> laptops = query.getResultList();

        transaction.commit();

        session.close();
        sessionFactory.close();
    }
}