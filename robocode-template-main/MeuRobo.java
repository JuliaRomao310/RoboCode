import dev.robocode.tankroyale.botapi.*;
import dev.robocode.tankroyale.botapi.events.*;

public class MeuRobo extends Bot {
    public static void main(String[] args) {
        new MeuRobo().start();
    }

    @Override
    public void run() {
        while (isRunning()) {
            forward(100);
            turnGunRight(360);
            back(100);
            turnGunRight(360);
        }
    }

    @Override
    public void onScannedBot(ScannedBotEvent e) {
        fire(1.0);
    }
}
