package com.javarush.zhdanovskikh.hibernate2.dao;

import com.javarush.zhdanovskikh.hibernate2.domain.*;
import org.hibernate.SessionFactory;

public class CountryDAO extends GenericDAO <Country>{
    public CountryDAO(SessionFactory sessionFactory) {
        super(Country.class, sessionFactory);
    }
}
