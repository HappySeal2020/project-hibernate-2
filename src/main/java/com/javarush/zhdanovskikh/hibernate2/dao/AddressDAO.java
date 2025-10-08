package com.javarush.zhdanovskikh.hibernate2.dao;

import com.javarush.zhdanovskikh.hibernate2.domain.*;
import org.hibernate.SessionFactory;

public class AddressDAO extends GenericDAO <Address>{
    public AddressDAO(SessionFactory sessionFactory) {
        super(Address.class, sessionFactory);
    }
}

