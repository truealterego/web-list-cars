package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarService {
    private List<Car> cars = new ArrayList<>();

    public CarService() {
        cars = new ArrayList<>();
        cars.add(new Car("BMW", "black", "2007"));
        cars.add(new Car("Tesla", "white", "2026"));
        cars.add(new Car("Mercedes Benz", "blue", "2004"));
        cars.add(new Car("Lexus", "yellow", "2015"));
        cars.add(new Car("Lada", "red", "1997"));
    }

    public List<Car> getCars(int count) {
        if (count <= 0 || count >= 5) {
            return cars;
        }
        return cars.stream().limit(count).collect(Collectors.toList());
    }
}
