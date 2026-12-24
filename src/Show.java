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
        this.listOfActors = new ArrayList<>(listOfActors);
    }

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.director = director;
        this.duration = duration;
        this.listOfActors = new ArrayList<>();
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

        if (!listOfActors.contains(addActor)) {
            listOfActors.add(addActor);
        } else {
            System.out.println("Актёр не будет добавляться. Он уже в списке актеров спектакля.");
        }

    }

    public int getDuration() {
        return duration;
    }

    public Director getDirector() {
        return director;
    }

    public ArrayList<Actor> getListOfActors() {
        return new ArrayList<>(listOfActors);
    }

    public void replaceActor(Actor newActor, String surnameOldActor) {

        if (!listOfActors.isEmpty()) {

            int index = -1;
            for (int i = 0; i < listOfActors.size(); i++) {
                if (listOfActors.get(i).getSurname().equals(surnameOldActor)) {
                    index = i;
                }
            }

            if (index < 0) {
                System.out.println("Актёр с фамилией " + surnameOldActor + " отсутствует!");
            } else {
                if (!listOfActors.contains(newActor)) {
                    listOfActors.remove(index);
                    listOfActors.add(newActor);
                    System.out.println("Актёра с фамилией " + surnameOldActor + " заменили на " + newActor.getSurname());
                } else {
                    System.out.println("Новый актёр с фамилией " + newActor.getSurname() + " в списках. Изменения отсутствовали!");
                }
            }
        } else {
            System.out.println("Список с актерами пуст!");
        }

    }
}
