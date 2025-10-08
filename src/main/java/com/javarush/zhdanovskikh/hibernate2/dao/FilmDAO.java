package com.javarush.zhdanovskikh.hibernate2.dao;

import com.javarush.zhdanovskikh.hibernate2.domain.*;
import org.hibernate.SessionFactory;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

public class FilmDAO extends GenericDAO<Film> {
    public FilmDAO(SessionFactory sessionFactory) {
        super(Film.class, sessionFactory);
    }

    public Film getFirstAvailableFilmForRent() {
        String hql = "select * from film where film_id not in (select distinct film_id from inventory where inventory_id in (select distinct inventory_id  from rental where return_date is null or return_date > rental_date))";
        NativeQuery<Film> query = getCurrentSession().createNativeQuery(hql, Film.class);
        //String hql = "select f from Film f where f.id not in (select distinct film.id from Inventory)";
        //Query <Film> query = getCurrentSession().createQuery(hql, Film.class);
        query.setMaxResults(1);
        return query.getSingleResult();
    }
}