package com.javarush.zhdanovskikh.hibernate2.dao;

import com.javarush.zhdanovskikh.hibernate2.domain.*;
import org.hibernate.SessionFactory;

public class InventoryDAO extends GenericDAO <Inventory>{
    public InventoryDAO(SessionFactory sessionFactory) {
        super(Inventory.class, sessionFactory);
    }
}