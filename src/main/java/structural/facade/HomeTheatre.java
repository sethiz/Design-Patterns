package structural.facade;

public class HomeTheatre {
    private DVDPlayer dvdPlayer;
    private Projector projector;
    private SurroundSound surroundSound;

    public HomeTheatre(DVDPlayer dvdPlayer, Projector projector, SurroundSound surroundSound) {
        this.dvdPlayer = dvdPlayer;
        this.projector = projector;
        this.surroundSound = surroundSound;
    }

    public void play() {
        dvdPlayer.on();
        projector.on();
        surroundSound.on();
    }

    public void stop() {
        dvdPlayer.off();
        projector.off();
        surroundSound.off();
    }
}
