import java.awt.*;
import java.util.ArrayList;

public abstract class Car implements Movable {
    private int nrDoors; // Number of doors on the car
    private Color color; // Color of the car
    private String modelName; // The car model name
    private double currentSpeed; // The current speed of the car
    public final Engine carEngine;
    public abstract double speedFactor();
    // public ArrayList<CarObserver> observers;

    //position and direction
    private double x = 0.0; // position
    private double y = 0.0; // position
    private int direction = 0; // direction

    public Car(int nrDoors, Color color,double enginePower,  String modelName) {
        this.nrDoors = nrDoors;
        this.color = color;
        this.modelName = modelName;
        this.carEngine = new Engine(enginePower);
    }

    public int getNrDoors() {
        return nrDoors;}

    public double getEnginePower() {

        return carEngine.getEnginePower();
    }
    public double getCurrentSpeed()
    {
        return carEngine.getCurrentSpeed();
    }

    public Color getColor() {

        return color;
    }

    // Added get methods to retrieve position data for move test unit.

    public double getX() {return x;}

    public double getY() {return y;}

    public int getDirection() {return direction;}

    public String getModelName() {
        return modelName;
    }

    public void setColor(Color clr) {
        color = clr;
    }

    // TODO Fix in task 4
    public void gas(double amount) {
        if (amount>1) {
            amount=1;
        }else if (amount<0){
            amount = 0;
        }
        currentSpeed = carEngine.incrementSpeed(amount, speedFactor());
    }
    // TODO Fix in task 4
    public void brake(double amount) {
        if (amount>1){
            amount = 1;
        } else if (amount<0){
            amount = 0;
        }
        currentSpeed = carEngine.decrementSpeed(amount, speedFactor());
    }

    @Override
    public void move(){

        if(direction == 0){ // north
            y += getCurrentSpeed();
        } else if(direction == 1) { //east
            x += getCurrentSpeed();
        } else if(direction == 2){ //south
            y -= getCurrentSpeed();
        } else if(direction == 3){ //west
            x -= getCurrentSpeed();

        }
    //    for (CarObserver observer : observers) {
    //        observer.onPositionChange();
        }


    @Override
    public void turnLeft(){
        direction = (direction + 3) %4 ;
    }
    @Override
    public void turnRight(){
        direction = (direction + 1) %4 ;
    }

    //public void addAsObserver(CarObserver observer) {
    //    observers.add(observer);
    }



