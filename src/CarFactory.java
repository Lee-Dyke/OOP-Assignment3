import java.awt.*;

public class CarFactory {

    public static Car createVolvo (){
        return new Volvo240(2, Color.red, 150);
    }
    public static Car createSaab(){
        return new Saab95(2, Color.red, 150);
    }
    public static Car createFerrari(){return new Ferrari12(2, Color.red, 600);}
    public static Car createRandom(){
        int choice = (int) (Math.random() * 3);
        return switch (choice) {
            case 0 -> createVolvo();
            case 1 -> createSaab();
            default-> createFerrari();
        };
    };

}
