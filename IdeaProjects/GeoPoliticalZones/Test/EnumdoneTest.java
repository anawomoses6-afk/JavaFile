import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EnumdoneTest {

    @Test
    public void testThatSouthSouthZoneCanBeCreated() {
        Enumdone.Enum zone = Enumdone.Enum.SOUTHSOUTH;
        assertNotNull(zone);
    }

    @Test
    public void testThatSouthSouthHasSixStates() {
        String[] states = Enumdone.Enum.SOUTHSOUTH.getZone();
        assertEquals(6, states.length);
    }

    @Test
    public void testThatNorthEastHasSixStates() {
        String[] states = Enumdone.Enum.NORTHEAST.getZone();
        assertEquals(6, states.length);
    }

    @Test
    public void testThatNorthCentralHasSevenStates() {
        String[] states = Enumdone.Enum.NORTHCENTRAL.getZone();
        assertEquals(7, states.length);
    }

    @Test
    public void testThatSouthEastHasFiveStates() {
        String[] states = Enumdone.Enum.SOUTHEAST.getZone();
        assertEquals(5, states.length);
    }

    @Test
    public void testThatSouthWestHasSixStates() {
        String[] states = Enumdone.Enum.SOUTHWEST.getZone();
        assertEquals(6, states.length);
    }

    @Test
    public void testThatNorthWestHasSevenStates() {
        String[] states = Enumdone.Enum.NORTHWEST.getZone();
        assertEquals(7, states.length);
    }

    @Test
    public void testThatSouthWestContainsLagos() {
        String[] states = Enumdone.Enum.SOUTHWEST.getZone();
        assertTrue(java.util.Arrays.asList(states).contains("Lagos"));
    }

    @Test
    public void testThatSouthSouthContainsRivers() {
        String[] states = Enumdone.Enum.SOUTHSOUTH.getZone();
        assertTrue(java.util.Arrays.asList(states).contains("Rivers"));
    }

    @Test
    public void testThatNorthWestContainsKano() {
        String[] states = Enumdone.Enum.NORTHWEST.getZone();
        assertTrue(java.util.Arrays.asList(states).contains("Kano"));
    }

    @Test
    public void testThatZoneDoesNotReturnNull() {
        for (Enumdone.Enum zone : Enumdone.Enum.values()) {
            assertNotNull(zone.getZone());
        }
    }
}