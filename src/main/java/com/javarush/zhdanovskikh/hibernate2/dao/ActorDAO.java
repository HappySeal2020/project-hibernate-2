package com.javarush.zhdanovskikh.hibernate2.dao;

import com.javarush.zhdanovskikh.hibernate2.domain.Actor;
import org.hibernate.SessionFactory;

public class ActorDAO extends GenericDAO <Actor>{
    public ActorDAO(SessionFactory sessionFactory) {
        super(Actor.class, sessionFactory);
    }
}
