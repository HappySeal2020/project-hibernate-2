package com.javarush.zhdanovskikh.hibernate2.dao;

import com.javarush.zhdanovskikh.hibernate2.domain.*;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

public class CityDAO extends GenericDAO <City>{
    public CityDAO(SessionFactory sessionFactory) {
        super(City.class, sessionFactory);
    }

    public City getByName(final String name) {
        Query<City> query = getCurrentSession().createQuery("from City where city = :name");
        query.setParameter("name", name);
        query.setMaxResults(1);
        return query.getSingleResult();
    }
}