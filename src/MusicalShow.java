import java.util.ArrayList;

public class MusicalShow extends Show{

    private final Person musicAuthor;
    private final String librettoText; // текст с действующими лицами и описанием

    public MusicalShow(Show show, Person musicAuthor, String librettoText) {
        super(show.getTitle(),show.getDuration(),show.getDirector(),show.getListOfActors());
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }

    public MusicalShow(String title, int duration, Director director, ArrayList<Actor> listOfActors,
                       Person musicAuthor, String librettoText) {
        super(title,duration,director,listOfActors);
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }

    public void printLibrettoText() {
        System.out.println(this.getLibrettoText());
    }

    public String getLibrettoText() {
        return librettoText;
    }

    public Person getMusicAuthor() {
        return musicAuthor;
    }

    @Override
    public String getTitle() {
        return super.getTitle();
    }

    @Override
    public int getDuration() {
        return super.getDuration();
    }

    @Override
    public Director getDirector() {
        return super.getDirector();
    }

    @Override
    public ArrayList<Actor> getListOfActors() {
        return super.getListOfActors();
    }

}
