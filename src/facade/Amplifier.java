package facade;

public class Amplifier {
    StreamingPlayer streamingPlayer;
    int volume;

    public void on() {
        System.out.println("Amplifier is turned on");
    }

    public void setStreamingPlayer(StreamingPlayer player) {
        this.streamingPlayer = player;
        System.out.println("Amplifier has been set");
    }

    public void setSurroundSound() {
        System.out.println("Amplifier has been set surround sound");
    }

    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("Amplifier has been set volume " + volume);
    }

    public void off() {
        System.out.println("Amplifier has been off");
    }
}
