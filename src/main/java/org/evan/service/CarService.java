package org.evan.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.evan.model.Car;

@ApplicationScoped
public class CarService {
    @PersistenceContext(unitName = "carPU")
    private EntityManager entityManager;

    public List<Car> findAll() {
        return entityManager.createQuery("select c from Car c order by c.id", Car.class)
                .getResultList();
    }

    public Car findById(Long id) {
        return entityManager.find(Car.class, id);
    }

    @Transactional
    public void create(Car car) {
        entityManager.persist(car);
    }

    @Transactional
    public Car update(Car car) {
        return entityManager.merge(car);
    }

    @Transactional
    public void delete(Long id) {
        Car car = entityManager.find(Car.class, id);
        if (car != null) {
            entityManager.remove(car);
        }
    }
}
