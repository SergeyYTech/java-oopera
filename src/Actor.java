import java.util.Objects;

public class Actor extends Person {

    private final int height; // рост актера

    public Actor(Person person, int height) {
        super(person.getName(), person.getSurname(), person.getGender());
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Actor actor = (Actor) o;
        return Double.compare(height, actor.height) == 0 && Objects.equals(super.getName(), actor.getName())
                && Objects.equals(super.getSurname(), actor.getSurname());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.getName(), super.getSurname(), height);
    }

    @Override
    public String toString() {
        return super.getName() + " " + super.getSurname() + " (" + this.getHeight() + " см.)";
    }
}
