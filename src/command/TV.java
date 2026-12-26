package command;

public class TV {
    public String location;
    public String inputChannel;
    public int volume;

    public TV(String location) {
        this.location = location;
        this.inputChannel = "IslamTV";
        this.volume = 10;
    }

    public void on() {
        System.out.println("TV on");
    }

    public void off() {
        System.out.println("TV off");
    }

    public void setInputChannel(String inputChannel) {
        this.inputChannel = inputChannel;
        System.out.println("TV setInputChannel " + inputChannel);
    }

    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("TV setVolume " + volume);
    }
}
