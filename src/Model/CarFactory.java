package Model;

import java.util.Random;
import java.util.ArrayList;

public class CarFactory {
    private ArrayList<Car> cars = new ArrayList<>();
    private Random r = new Random();

    public ArrayList<Car> getCars() {
        return cars;
    }

    public void addCar() {
        int r2 = r.nextInt(2);
        int rx500 = r.nextInt(500);
        int ry500 = r.nextInt(500);

        if(cars.size() < 10){
            if (r2 == 0){
                cars.add(new Saab95(rx500, ry500));
            }

            if (r2 == 1){
                cars.add(new Volvo240(rx500, ry500));
            }
        }
    }

    public void removeCar(){
        if(cars.size() > 0){
            cars.removeLast();
        }
    }

}
