public class Opera extends MusicalShow {

    private final int choirSize; // количество людей в хоре

    public Opera(MusicalShow musicalShow, int choirSize) {
        super(musicalShow.getTitle(), musicalShow.getDuration(), musicalShow.getDirector(),
                musicalShow.getListOfActors(), musicalShow.getMusicAuthor(), musicalShow.getLibrettoText());
        this.choirSize = choirSize;
    }

    public int getChoirSize() {
        return this.choirSize;
    }
}
