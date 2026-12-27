package facade;

public class StreamingPlayer {
    String movie;
    public void on() {
        System.out.println("Streaming player turned on");
    }

    public void play(String movie) {
        this.movie = movie;
        System.out.println("Streaming player movie " + movie);
    }

    public void stop() {
        System.out.println("Streaming player stopped");
    }

    public void off() {
        System.out.println("Streaming player off");
    }
}
