package com.javarush.zhdanovskikh.hibernate2.dao;

import com.javarush.zhdanovskikh.hibernate2.domain.*;
import org.hibernate.SessionFactory;

public class PaymentDAO extends GenericDAO <Payment>{
    public PaymentDAO(SessionFactory sessionFactory) {
        super(Payment.class, sessionFactory);
    }
}