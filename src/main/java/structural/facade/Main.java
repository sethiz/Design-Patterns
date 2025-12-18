package structural.facade;

public class Main {
    public static void main(String[] args) {
        HomeTheatre homeTheatre = new HomeTheatre(new DVDPlayer(), new Projector(), new SurroundSound());
        homeTheatre.play();
        System.out.println();
        homeTheatre.stop();
    }
}
