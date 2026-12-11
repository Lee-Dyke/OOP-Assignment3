import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TimerListener {

    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new CarTimerListener());

    // The frame that represents this instance View of the MVC pattern
    private ArrayList<CarObserver> observers = new ArrayList<>();
    public void addObserver(CarObserver observer){observers.add(observer);};
    private void notifyObservers(){
        for (CarObserver observer : observers){
            observer.onPositionChange();
        }
    }
    // TODO A list of cars, modify if needed
    public static ArrayList<Car> cars = new ArrayList<>();

    public void startTimer() {
        this.timer.start();
    }


    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class CarTimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            for (int i=0; i<cars.size(); i++) {
                cars.get(i).move();
                int x = (int) Math.round(cars.get(i).getX());
                int y = (int) Math.round(cars.get(i).getY());
                 if (x>700 && cars.get(i).getDirection() == 1){
                    cars.get(i).turnLeft();
                    cars.get(i).turnLeft();
                } else if (y>500 && cars.get(i).getDirection() == 0){
                    cars.get(i).turnLeft();
                    cars.get(i).turnLeft();
                } else if (y < 0 && cars.get(i).getDirection() == 2){
                    cars.get(i).turnLeft();
                    cars.get(i).turnLeft();
                }else if (x < 0 && cars.get(i).getDirection() == 3){
                    cars.get(i).turnLeft();
                    cars.get(i).turnLeft();
                }
            }
            notifyObservers();
        }
    }

}


