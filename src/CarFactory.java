import java.awt.*;

public class CarFactory {

    public static Car createVolvo (){
        return new Volvo240(2, Color.red, 150);
    }
    public static Car createSaab(){
        return new Saab95(2, Color.red, 150);
    }

}
