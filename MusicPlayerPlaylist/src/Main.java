//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DoublyLinkedPlaylist pl = new DoublyLinkedPlaylist();
        pl.addSong("Wood");
        pl.addSong("Honey");
        pl.addSong("Opalite");
        pl.addSong("Die With a Smile");
        pl.addSong("Lover Story");
        pl.printPlaylist();
        pl.removeCurrent();
        pl.printPlaylist();
        pl.nextSong();

    }
}