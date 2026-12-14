import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MP3PlayerTest {

    private MP3Player mp3;

    @BeforeEach
    void setUp() {
        mp3 = new MP3Player();
    }

    @Test
    void testThatMP3PlayerCanBeCreated() {
        assertNotNull(mp3);
    }

    @Test
    void testThatMP3PlayerCanBeTurnedOn() {
        mp3.turnOn();

        assertTrue(mp3.isOn());
    }

    @Test
    void testMP3PlayerCanPlaySong() {
        mp3.turnOn();
        mp3.playSong();

        assertTrue(mp3.isPlaying());
    }

    @Test
    void testThatMP3PlayerCanPauseTheCurrentSong() {
        mp3.turnOn();
        mp3.playSong();
        mp3.pauseSong();

        assertFalse(mp3.isPlaying());
    }

    @Test
    void testThatMP3PlayerCanSetVolumeToFive() {
        mp3.setVolume(5);

        assertEquals(5, mp3.getVolume());
    }

    @Test
    void testVolumeCannotGoAboveTen() {
        mp3.setVolume(10);
        mp3.increaseVolume();

        assertEquals(10, mp3.getVolume());
    }

    @Test
    void testVolumeCannotGoBelowZero() {
        mp3.setVolume(0);
        mp3.decreaseVolume();

        assertEquals(0, mp3.getVolume());
    }

    @Test
    void testThatMP3PlayerCanBeMuted() {
        mp3.mute();

        assertTrue(mp3.isMuted());
    }

    @Test
    void testThatMP3PlayerCanBeUnmuted() {
        mp3.mute();
        mp3.unmute();

        assertFalse(mp3.isMuted());
    }

    @Test
    void testThatMP3PlayerTurnsOffAndStopsPlaying() {
        mp3.turnOn();
        mp3.playSong();
        mp3.turnOff();

        assertFalse(mp3.isOn());
        assertFalse(mp3.isPlaying());
    }

    @Test
    void testSongCannotPlayWhenMP3PlayerIsOff() {
        mp3.playSong();

        assertFalse(mp3.isPlaying());
    }
}