import java.util.ArrayList;

public class Show {
    private final String title; // название спектакля
    private final int duration; // длительность в минутах
    private final Director director; // режиссер
    private final ArrayList<Actor> listOfActors; // список актеров

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.director = director;
        this.duration = duration;
        this.listOfActors = listOfActors;
    }

    public void printListOfActors() {
        System.out.println("Список всех актеров спектакля '" + getTitle() + "':");
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public String getTitle() {
        return title;
    }

    public void addNewActorToShow(Actor addActor) {

        if (!this.getListOfActors().isEmpty()) {
            boolean isActor = false;
            for (Actor actor : this.getListOfActors()) {
                if (actor.equals(addActor)) {
                    isActor = true;
                    break;
                }
            }

            if (isActor) {
                System.out.println("Актёр не будет добавляться. Он уже в списке актеров спектакля.");
            } else {
                listOfActors.add(addActor);
            }
        } else {
            listOfActors.add(addActor);
        }
    }

    public int getDuration() {
        return duration;
    }

    public Director getDirector() {
        return director;
    }

    public ArrayList<Actor> getListOfActors() {
        return listOfActors;
    }

    public void removeActorFromShow(Actor NewActor, String surnameOldActor) {

        if (!this.getListOfActors().isEmpty()) {

            int index = -1;
            for (int i = 0; i < this.getListOfActors().size(); i++) {
                if (this.getListOfActors().get(i).getSurname().equals(surnameOldActor)) {
                    index = i;
                }
            }

            if (index < 0) {
                System.out.println("Актёр с фамилией " + surnameOldActor + " отсутствует!");
            } else {
                listOfActors.remove(index);
                listOfActors.add(NewActor);
                System.out.println("Актёра с фамилией " + surnameOldActor + " заменили на " + NewActor.getSurname());
            }
        } else {
            System.out.println("Список с актерами пуст!");
        }
    }
}
