package task1;

public class Main {
    public static void main(String[] args) {
        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(tv, audio, dvd, console);

        homeTheater.watchMovie();

        homeTheater.setVolume(30);

        homeTheater.playGame("FIFA 25");

        homeTheater.listenToMusic();

        homeTheater.shutDown();
    }
}
