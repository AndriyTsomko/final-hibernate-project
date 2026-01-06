package com.javarush.dao;

import com.javarush.domain.City;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

public class CityDAO {
    private final SessionFactory sessionFactory;

    public CityDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<City> getItems(int offSet, int limit) {
        Query<City> query = sessionFactory.getCurrentSession().createQuery("from City", City.class);
        query.setFirstResult(offSet);
        query.setMaxResults(limit);
        return query.list();
    }

    public int getTotalCount() {
        Long count = sessionFactory
                .getCurrentSession()
                .createQuery("select count(c) from City c", Long.class)
                .getSingleResult();

        return Math.toIntExact(count);
    }

    public City getById(Integer id) {
        Query<City> query = sessionFactory.getCurrentSession().createQuery("select c from City c join fetch c.country where c.id = :ID", City.class);
        query.setParameter("ID", id);
        return query.getSingleResult();
    }

}
