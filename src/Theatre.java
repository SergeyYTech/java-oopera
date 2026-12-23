import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {

        System.out.println("---------Инициализируем объекты---------");
        System.out.println("----------------------------------------");
        System.out.println("------------------Актеры----------------");

        Actor actor1 = new Actor(new Person("Петр", "Петров", Gender.MALE), 170);
        Actor actor2 = new Actor(new Person("Елизавета", "Сидорова", Gender.FEMALE), 180);
        Actor actor3 = new Actor(new Person("Иван", "Иванов", Gender.MALE), 179);

        System.out.println(actor1);
        System.out.println(actor2);
        System.out.println(actor3);
        System.out.println("----------------------------------------");

        System.out.println("--------Формируем списки актеров--------");
        ArrayList<Actor> listOfActors1 = new ArrayList<>();
        ArrayList<Actor> listOfActors2 = new ArrayList<>();
        ArrayList<Actor> listOfActors3 = new ArrayList<>();
        System.out.println("----------------------------------------");

        System.out.println("Создаем директора, музыкантов и хореографа");

        Director director1 = new Director(new Person("Николай", "Яковлев", Gender.MALE), 5);
        Director director2 = new Director(new Person("Семен", "Игнатьев", Gender.MALE), 3);
        Person musicAuthor = new Person("Глеб", "Семенов", Gender.MALE);
        Person choreographer = new Person("Вероника", "Алексеева", Gender.FEMALE);

        System.out.println("----------------------------------------");
        System.out.println("---------Создаем три постановки----------");
        Show show = new Show("Спектакль 'Морозко'", 120, director1, listOfActors1);
        Ballet ballet = new Ballet(new MusicalShow("Балет 'Щелкунчик'", 360, director2, listOfActors1, musicAuthor, "Либретто1 "), choreographer);
        Opera opera = new Opera(new MusicalShow("Опера 'Травиата'", 360, director1, listOfActors1, musicAuthor, "Либретто2 "), 2);

        System.out.println("----------------------------------------");
        System.out.println("Режиссер постановки с названием " + show.getTitle() + " ---> " + show.getDirector());
        System.out.println("Режиссер балета с названием " + ballet.getTitle() + " ---> " + ballet.getDirector());
        System.out.println("Режиссер оперы с названием " + opera.getTitle() + " ---> " + opera.getDirector());
        System.out.println("----------------------------------------");


        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");

        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");

        show.addNewActorToShow(actor1);
        show.printListOfActors();
        show.addNewActorToShow(actor3);
        show.printListOfActors();
        show.addNewActorToShow(actor3);
        show.printListOfActors();

        System.out.println("----------------------------------------");

        ballet.addNewActorToShow(actor2);
        ballet.printListOfActors();
        ballet.addNewActorToShow(actor3);
        ballet.printListOfActors();

        System.out.println("----------------------------------------");

        opera.addNewActorToShow(actor3);
        opera.printListOfActors();
        opera.addNewActorToShow(actor2);
        opera.printListOfActors();

        System.out.println("----------------------------------------");

        ballet.printListOfActors();
        opera.printListOfActors();
        show.printListOfActors();

        System.out.println("----------------------------------------");
        System.out.println("-----------Замена актера----------------");
        System.out.println("----------------------------------------");
        opera.replaceActor(actor1, "Сидорова");
        opera.printListOfActors();

        System.out.println("----------------------------------------");
        System.out.println("------Замена несуществующего актера-----");
        System.out.println("----------------------------------------");

        ballet.replaceActor(actor3, "Алексеев");
        ballet.printListOfActors();

        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");

        ballet.printLibrettoText();
        opera.printLibrettoText();

    }
}
