import java.awt.*;

void main() {
    // Instance of this class
    CarController cc = new CarController();
    TimerListener tl = new TimerListener();

    // TODO uncomment, and adapt if necessary
    TimerListener.cars.add(new Volvo240(2, Color.red, 150));
    TimerListener.cars.add(new Saab95(2, Color.red, 150));
    // Start a new view and send a reference to the controller
    tl.frame = new CarView("CarSim 1.0", cc);
    tl.startTimer();
}