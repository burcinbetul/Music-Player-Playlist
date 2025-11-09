public class Song {
    public String title;
    public Song next;
    public Song prev;

    public Song(String title){
        this.title = title;
        next = null;
        prev = null;
    }
}
