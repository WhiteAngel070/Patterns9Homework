package task1;

class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.console = console;
    }

    public void watchMovie() {
        System.out.println("\n=== Подготовка к просмотру фильма ===");
        tv.turnOn();
        audio.turnOn();
        audio.setVolume(20);
        dvd.play();
    }

    public void shutDown() {
        System.out.println("\n=== Выключение системы ===");
        dvd.stop();
        audio.turnOff();
        tv.turnOff();
    }

    public void playGame(String game) {
        System.out.println("\n=== Запуск игровой системы ===");
        tv.turnOn();
        audio.turnOn();
        console.turnOn();
        console.startGame(game);
    }

    public void listenToMusic() {
        System.out.println("\n=== Воспроизведение музыки ===");
        tv.turnOn();
        audio.turnOn();
        audio.setVolume(15);
        System.out.println("Музыка воспроизводится через аудиосистему");
    }

    public void setVolume(int level) {
        audio.setVolume(level);
    }
}

