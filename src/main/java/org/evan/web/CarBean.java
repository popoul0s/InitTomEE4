package org.evan.web;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import org.evan.model.Car;
import org.evan.service.CarService;

@Named("carBean")
@ViewScoped
public class CarBean implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String BRAND = "BMW";

    @Inject
    private CarService carService;

    private List<Car> cars;
    private Car current;

    @PostConstruct
    public void init() {
        refresh();
        current = new Car();
        current.setBrand(BRAND);
    }

    public void refresh() {
        cars = carService.findAll();
    }

    public void prepareNew() {
        current = new Car();
        current.setBrand(BRAND);
    }

    public void edit(Car car) {
        if (car != null && car.getId() != null) {
            current = carService.findById(car.getId());
        }
    }

    public void save() {
        if (current.getBrand() == null || current.getBrand().isBlank()) {
            current.setBrand(BRAND);
        }
        if (current.getId() == null) {
            carService.create(current);
        } else {
            carService.update(current);
        }
        refresh();
        prepareNew();
    }

    public void delete(Car car) {
        if (car != null && car.getId() != null) {
            carService.delete(car.getId());
            refresh();
            if (current != null && car.getId().equals(current.getId())) {
                prepareNew();
            }
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public Car getCurrent() {
        return current;
    }

    public void setCurrent(Car current) {
        this.current = current;
    }
}
