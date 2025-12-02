package module4;
import vehicles.*;

public class VehicleMain {
    public static void main(String[] args) {
        Vehicle v;

        v = new Bike(); v.speed();
        v = new Car(); v.speed();
    }
}
