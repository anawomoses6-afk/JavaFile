import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MachineTest {
    private Machine machine;

    @BeforeEach
    public void setUp() {
        machine = new Machine();
    }

    @Test
    public void testThatMachineCanBeCreated() {
        assertNotNull(machine);
    }

    @Test
    public void testThatMachineStartsOff() {
        assertEquals(MachineState.OFF, machine.getState());
    }

    @Test
    public void testThatFirstButtonPressChangesMachineToOffAuto() {
        machine.pressButton();

        assertEquals(MachineState.OFF_AUTO, machine.getState());
    }

    @Test
    public void testThatSecondButtonPressChangesMachineToOn() {
        machine.pressButton();
        machine.pressButton();

        assertEquals(MachineState.ON, machine.getState());
    }

    @Test
    public void testThatThirdButtonPressChangesMachineToOnAuto() {
        for (int count = 0; count < 3; count++) {
            machine.pressButton();
        }

        assertEquals(MachineState.ON_AUTO, machine.getState());
    }

    @Test
    public void testThatFourthButtonPressChangesMachineToOff() {
        for (int count = 0; count < 4; count++) {
            machine.pressButton();
        }

        assertEquals(MachineState.OFF, machine.getState());
    }

    @Test
    public void testThatFifthButtonPressChangesMachineToOffAuto() {
        for (int count = 0; count < 5; count++) {
            machine.pressButton();
        }

        assertEquals(MachineState.OFF_AUTO, machine.getState());
    }

    @Test
    public void testThatMachineContinuesCyclingThroughStates() {
        for (int count = 0; count < 6; count++) {
            machine.pressButton();
        }

        assertEquals(MachineState.OFF, machine.getState());
    }
}