package org.example.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.DetachedCriteria;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.Serializable;
import java.util.Collection;

public abstract class HibernateDAO<T extends Serializable> implements GenericDAO<T> {

    protected DetachedCriteria createCriteria() {
        return DetachedCriteria.forClass(getEntityClass());
    }

    @Autowired
    protected SessionFactory sessionFactory;

    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    public void save(final T entity) {
        getCurrentSession().persist(entity);
    }

    public void delete(final T entity) {
        getCurrentSession().delete(entity);
    }

    protected abstract Class<T> getEntityClass();

    @Override
    public T findOne(final Integer id) {
        return getCurrentSession().get(getEntityClass(), id);
    }

    @SuppressWarnings("unchecked")
    protected Collection<T> find(DetachedCriteria criteria) {
        return criteria.getExecutableCriteria(getCurrentSession()).list();
    }

//    @SuppressWarnings("unchecked")
//    protected Collection<T> find(DetachedCriteria criteria, PagingParams params) {
//        return criteria.getExecutableCriteria(getCurrentSession())
//                .setMaxResults(params.getPer_page())
//                .setFirstResult(params.evaluateFrom()).list();
//    }

    @SuppressWarnings("unchecked")
    protected T findOne(DetachedCriteria criteria) {
        return (T) criteria.getExecutableCriteria(getCurrentSession()).uniqueResult();
    }

    @Override
    @SuppressWarnings("unchecked")
    public Collection<T> findAll() {
        return getCurrentSession().createQuery("from " + getEntityClass().getName()).list();
    }


}
