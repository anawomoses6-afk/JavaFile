public class Television {

    private boolean isOn;
    private int volume;
    private int channel;
    private boolean isMuted;


    public Television() {
        isOn = false;
        volume = 10;
        channel = 1;
        isMuted = false;
    }

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public void increaseVolume() {
        if (volume < 100) {
            volume++;
        }
    }

    public void decreaseVolume() {
        if (volume > 0) {
            volume--;
        }
    }

    public void changeChannel(int channel) {
        if (channel > 0) {
            this.channel = channel;
        }
    }

    public void mute() {
        isMuted = true;
    }

    public void unmute() {
        isMuted = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public int getVolume() {
        return volume;
    }

    public int getChannel() {
        return channel;
    }

    public boolean isMuted() {
        return isMuted;
    }
}