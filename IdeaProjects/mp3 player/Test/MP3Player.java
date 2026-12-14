public class MP3Player {

    private boolean on = false;
    private boolean playing = false;
    private boolean muted = false;
    private int volume = 5;


    public void turnOn() {
        on = true;
    }


    public void turnOff() {
        on = false;
        playing = false;
    }


    public boolean isOn() {
        return on;
    }

    public void playSong() {
        if (on) {
            playing = true;
        }
    }


    public void pauseSong() {
        playing = false;
    }


    public boolean isPlaying() {
        return playing;
    }


    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 10) {
            this.volume = volume;
        }
    }


    public int getVolume() {
        return volume;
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


    public void mute() {
        muted = true;
    }


    public void unmute() {
        muted = false;
    }


    public boolean isMuted() {
        return muted;
    }
}