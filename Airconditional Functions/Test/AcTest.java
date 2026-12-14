import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.beans.Transient;

    public class AirConditionerTest {

        @Test
        void testThatACIsTurnOn() {
            AirConditioner ac = new AirConditioner();
            ac.turnOn();
            assertEquals(true, ac.isOn());
        }

        @Test
        void testTurnOff() {
            AirConditioner ac = new AirConditioner();
            ac.turnOn(); // Turn it on first
            ac.turnOff();
            assertEquals(false, ac.isOn());
        }

        @Test
        void testIncreaseTemperature() {
            AirConditioner ac = new AirConditioner();
            ac.turnOn();
            double initialTemp = ac.getTemperature();
            ac.increaseTemperature();
            assertEquals(initialTemp + 1, ac.getTemperature());
        }

        @Test
        void testDecreaseTemperature() {
            AirConditioner ac = new AirConditioner();
            ac.turnOn();
            double initialTemp = ac.getTemperature();
            ac.decreaseTemperature();
            assertEquals(initialTemp - 1, ac.getTemperature());
        }

        @Test
        void testIncreaseTemperatureCannotGoAbove30() {
            AirConditioner ac = new AirConditioner();
            ac.turnOn();
            for (int i = 0; i < 10; i++) {
                ac.increaseTemperature();
            }
            assertEquals(30.0, ac.getTemperature());
        }

        @Test
        void testDecreaseTemperatureCannotGoBelow16() {
            AirConditioner ac = new AirConditioner();
            ac.turnOn();
            for (int i = 0; i < 10; i--) {
                ac.decreaseTemperature();
            }
            assertEquals(16.0, ac.getTemperature());

        }
    }

}
