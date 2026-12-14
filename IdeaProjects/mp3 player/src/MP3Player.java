public class MP3Player {

    private boolean isOn;
    private boolean isPlaying;
    private boolean isMuted;
    private int volume;

    public MP3Player() {
        this.isOn = false;
        this.isPlaying = false;
        this.isMuted = false;
        this.volume = 0;
    }

    public void turnOn() {
        this.isOn = true;
    }

    public void turnOff() {
        this.isOn = false;
        this.isPlaying = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public void playSong() {
        if (isOn) {
            this.isPlaying = true;
        }
    }

    public void pauseSong() {
        this.isPlaying = false;
    }

    public boolean isPlaying() {
        return isPlaying;
    }

    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 10) {
            this.volume = volume;
        }
    }

    public void increaseVolume() {
        if (volume < 10) {
            volume++;
        }
    }

    public void decreaseVolume() {
        if (volume > 0) {
            volume--;
        }
    }

    public int getVolume() {
        return volume;
    }

    public void mute() {
        this.isMuted = true;
    }

    public void unmute() {
        this.isMuted = false;
    }

    public boolean isMuted() {
        return isMuted;
    }
}