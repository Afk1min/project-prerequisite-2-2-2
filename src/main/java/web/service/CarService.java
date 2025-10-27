package web.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import web.model.Car;

@Service
public class CarService {

    private List<Car> cars;

    public CarService() {
        cars = new ArrayList<>();
        cars.add(new Car("Kia", "Blue", 2020));
        cars.add(new Car("Hyundai", "Red", 2021));
        cars.add(new Car("Genesis", "White", 2022));
        cars.add(new Car("Ssangyuong", "Black", 2023));
        cars.add(new Car("Daewoo", "Yellow", 2024));
    }

    public List<Car> getCars(int count) {
        if (count < 0) {
            count = 0;
        }
        if (count >=5) {
            return new ArrayList<>(cars);
        }
        return new ArrayList<>(cars.subList(0, count));
    }
}
