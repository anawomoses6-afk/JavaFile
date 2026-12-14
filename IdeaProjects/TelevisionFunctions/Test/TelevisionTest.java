import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TelevisionTest {

    private Television tv;

    @BeforeEach
    void setUp() {
        tv = new Television();
    }

    @Test
    void testThatTelevisionCanBeCreated() {
        assertNotNull(tv);
    }

    @Test
    void testThatTelevisionCanBeTurnedOn() {
        tv.turnOn();

        assertTrue(tv.isOn());
    }

    @Test
    void testThatTelevisionCanBeTurnedOff() {
        tv.turnOn();
        tv.turnOff();

        assertFalse(tv.isOn());
    }

    @Test
    void testThatVolumeCanBeIncreased() {
        tv.increaseVolume();

        assertEquals(11, tv.getVolume());
    }

    @Test
    void testThatVolumeCanBeDecreased() {
        tv.decreaseVolume();

        assertEquals(9, tv.getVolume());
    }

    @Test
    void testThatChannelCanBeChanged() {
        tv.changeChannel(5);

        assertEquals(5, tv.getChannel());
    }

    @Test
    void testThatTelevisionCanBeMuted() {
        tv.mute();

        assertTrue(tv.isMuted());
    }

    @Test
    void testThatTelevisionCanBeUnmuted() {
        tv.mute();
        tv.unmute();

        assertFalse(tv.isMuted());
    }
}