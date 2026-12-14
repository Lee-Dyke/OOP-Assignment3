import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements CarObserver {
    // Just a single image, TODO: Generalize
    //Key -> Value, model name to picture (like dictionary in python)
    Map<String,BufferedImage> carsPics = new HashMap<>();
    // To keep track of a single car's position

    ArrayList<Point> points = new ArrayList<Point>();

    // TODO: Make this general for all cars
    void moveit(int carIndex, int x, int y) {
        points.get(carIndex).x = x;
        points.get(carIndex).y = y;
    }

    // Initializes the panel and reads the images
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        points.add(new Point(0, 0));
        points.add(new Point(200, 200));
        // Print an error message in case file is not found with a try/catch block
        try {
            // You can remove the "pics" part if running outside of IntelliJ and
            // everything is in the same folder.
            // volvoImage = ImageIO.read(new File("Volvo240.jpg"));
            carsPics.put("Volvo240" ,ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg")));
            carsPics.put("Saab95", ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Saab95.jpg")));
            carsPics.put("Ferrari12", ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Ferrari12.jpg")));

        } catch (IOException ex)
        {
            ex.printStackTrace();
        }
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    // TODO: Change to suit your needs.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car : TimerListener.cars) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            BufferedImage img = carsPics.get(car.getModelName());
            g.drawImage(img, x, y, this);
        }

    }

    @Override
    public void onPositionChange(){
        //IO.println("Calling the observer");
        repaint();
    }
}
