public class DoublyLinkedPlaylist {
    public Song head;
    public Song tail;
    public Song current;

    public DoublyLinkedPlaylist(){
        head = null;
        tail = null;
        current = null;
    }
    public void addSong(String title){
        Song newSong = new Song(title);
        if(head == null){
            head = newSong;
            tail = newSong;
            current = newSong;
        }
        else{
            tail.next = newSong;
            newSong.prev = tail;
            tail = newSong;
        }
    }
    public void nextSong(){
        if(current == null) {
            System.out.println("End of the playlist.");
            return;
        }
        else {
            current = current.next;
            System.out.println("Now playing: " + current.title);
        }
    }
    public void previousSong(){
        if(current == null){
            System.out.println("Start of the playlist.");
            return;
        }
        if(current.prev == null){
            System.out.println("Already at the start of the playlist.");
        }
        else{
            current = current.prev;
            System.out.println("Now playing: " + current.title);
        }
    }
    public void removeCurrent(){
        if(current == null){
            System.out.println("Nothing the remove");
            return;
        }
        System.out.println("Removing: " + current.title);
        Song songToMoveTo = null;

        if (current.next != null) {
            songToMoveTo = current.next;
        }
        else if (current.prev != null) {
            songToMoveTo = current.prev;
        }

        if (current.prev != null) {
            current.prev.next = current.next;
        } else {
            head = current.next;
        }

        if (current.next != null) {
            current.next.prev = current.prev;
        } else {
            tail = current.prev;
        }


        current = songToMoveTo;

        if (current != null) {
            System.out.println("Now playing: " + current.title);
        } else {
            System.out.println("Playlist is now empty.");
        }

    }
    public void printPlaylist(){
        if(head == null){
            System.out.println("The playlist is empty.");
        }
        Song temp = this.head;
        while(temp != null){
            System.out.println(temp.title);
            temp = temp.next;
        }
    }

}
