import java.awt.Robot;
import java.awt.AWTException;

public class FareMotoru {
    Robot robot;

    public FareMotoru() {
        try {
            this.robot = new Robot();
        } catch (AWTException e) {
            System.out.println("Fare Bulunamadı!");
        }
    }
    public void fareyiOynat(int hedefX, int hedefY) {
        if (robot != null) {
            robot.mouseMove(hedefX, hedefY);
        }
    }
}
