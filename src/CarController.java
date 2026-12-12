import javax.swing.*;


/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in an appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {


    void gas(int amount) {
        // TODO adapt to your needs
        double gas = ((double) amount) / 100;
        for (Car car : TimerListener.cars) {
            car.gas(gas);
        }

    }

    void brake(int amount) {

        double brake = ((double) amount) / 100;
        for (Car car : TimerListener.cars) {
            car.brake(brake);
        }

    }

    void turnLeft() {
        for (Car car : TimerListener.cars) {
            car.turnLeft();
        }
    }

    void turnRight() {
        for (Car car : TimerListener.cars) {
            car.turnRight();
        }
    }

    public void turboOn() {
        for (Car car : TimerListener.cars) {
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOn();
            }
        }
    }

    public void turboOff() {
        for (Car car : TimerListener.cars) {
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOff();
            }

        }
    }
    public void start(){
        for (Car car : TimerListener.cars) {
            car.carEngine.startEngine();
        }
    }
    public void stop(){
        for (Car car : TimerListener.cars) {
            car.carEngine.stopEngine();
        }
    }
    public void addCar(){
        final int MAX_NUMBER_OF_CARS = 6;
        if (TimerListener.cars.size() < MAX_NUMBER_OF_CARS){
            TimerListener.cars.add(CarFactory.createRandom());
        }


    }
    public void removeCar() {
        if (!TimerListener.cars.isEmpty()) {
            TimerListener.cars.removeFirst();
        }
    }
}

