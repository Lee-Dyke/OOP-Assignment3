public class Engine {

    double enginePower;
    double currentSpeed;


    public Engine (double enginePower) {
        this.enginePower = enginePower;
    }

    public void startEngine() {
        currentSpeed = 0.1;
    }
    public void stopEngine() {
        currentSpeed = 0;
    }
    public double getEnginePower() {return enginePower;}
    public double getCurrentSpeed() {return currentSpeed;}



    public double incrementSpeed(double amount, double speedFactor) {
        currentSpeed = getCurrentSpeed() + speedFactor * amount;

        //conditional added to satisfy currentSpeed not exceeding enginePower.

        if (currentSpeed > this.getEnginePower()) {
            currentSpeed = this.getEnginePower();
        }
        return currentSpeed;
    }

    public double decrementSpeed(double amount, double speedFactor) {
        currentSpeed = getCurrentSpeed() - speedFactor * amount;

        //conditional added to satisfy currentSpeed not becoming negative.

        if (currentSpeed < 0){
            currentSpeed = 0;
        }
        return currentSpeed;
    }
}
