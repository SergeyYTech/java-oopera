public class Ballet extends MusicalShow {

    private final Person choreographer;

    public Ballet(MusicalShow musicalShow, Person choreographer) {
        super(musicalShow.getTitle(), musicalShow.getDuration(), musicalShow.getDirector(),
                musicalShow.getListOfActors(), musicalShow.getMusicAuthor(), musicalShow.getLibrettoText());
        this.choreographer = choreographer;
    }

    public Person getChoreographer() {
        return this.choreographer;
    }
}
