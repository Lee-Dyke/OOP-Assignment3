import java.awt.*;

void main() {
    // Instance of this class
    CarController cc = new CarController();
    TimerListener tl = new TimerListener();

    CarView frame = new CarView("CarSim 1.0", cc);
    tl.addObserver(frame.drawPanel);
    // TODO uncomment, and adapt if necessary
    TimerListener.cars.add(CarFactory.createVolvo());
    TimerListener.cars.add(CarFactory.createSaab());
    // Start a new view and send a reference to the controller

    tl.startTimer();
}