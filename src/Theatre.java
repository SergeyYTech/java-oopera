import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {

        System.out.println("---------Инициализируем объекты---------");
        System.out.println("----------------------------------------");
        System.out.println("------------------Актеры----------------");

        Actor actor1 = new Actor(new Person("Петр","Петров",  Gender.MALE), 170);
        Actor actor2 = new Actor(new Person("Елизавета","Сидорова",  Gender.FEMALE), 180);
        Actor actor3 = new Actor(new Person("Иван","Иванов",  Gender.MALE), 179);

        System.out.println(actor1);
        System.out.println(actor2);
        System.out.println(actor3);
        System.out.println("----------------------------------------");

        System.out.println("--------Формируем списки актеров--------");
        ArrayList<Actor> listOfActors1 = new ArrayList<>();
        //listOfActors1.add(actor1);
        //listOfActors1.add(actor2);
        ArrayList<Actor> listOfActors2 = new ArrayList<>();
        //listOfActors2.add(actor3);
        //listOfActors2.add(actor2);
        System.out.println("----------------------------------------");

        System.out.println("Создаем директора, музыкантов и хореографа");

        Director director1 = new Director(new Person("Николай", "Яковлев", Gender.MALE),5);
        Director director2 = new Director(new Person("Семен", "Игнатьев",  Gender.MALE),3);
        Person musicAuthor = new Person("Глеб", "Семенов",  Gender.MALE);
        Person choreographer = new Person("Вероника","Алексеева",  Gender.FEMALE);

        System.out.println("----------------------------------------");
        System.out.println("---------Создаем два спектакля----------");
        Show show1 = new Show("Дом", 120, director1, listOfActors1);
        Show show2 = new Show("Чиполлино", 360, director2, listOfActors2);

        System.out.println("----------------------------------------");
        System.out.println("Режиссер спектакля с названием " + show1.getTitle() + " ---> " + show1.getDirector());
        System.out.println("Режиссер спектакля с названием " + show2.getTitle() + " ---> " + show2.getDirector());
        System.out.println("----------------------------------------");

        MusicalShow musicalShow1 = new MusicalShow(show1,musicAuthor,"Либретто1 ");
        MusicalShow musicalShow2 = new MusicalShow(show2,musicAuthor,"Либретто2");

        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        musicalShow1.printListOfActors();

        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        musicalShow2.printListOfActors();
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");

        musicalShow1.addNewActorToShow(actor1);
        System.out.println("----------------------------------------");
        //musicalShow1.addNewActorToShow(actor2);
        System.out.println("----------------------------------------");
        musicalShow1.addNewActorToShow(actor3);
        System.out.println("----------------------------------------");

        musicalShow2.addNewActorToShow(actor1);
        System.out.println("----------------------------------------");
        //musicalShow2.addNewActorToShow(actor2);
        System.out.println("----------------------------------------");
        musicalShow2.addNewActorToShow(actor3);
        System.out.println("----------------------------------------");

        musicalShow1.printLibrettoText();
        musicalShow2.printLibrettoText();

        musicalShow1.printListOfActors();
        musicalShow2.printListOfActors();

        System.out.println("----------------------------------------");
        System.out.println("----------Удаление актера---------------");
        System.out.println("----------------------------------------");
        musicalShow1.removeActorFromShow(actor2,"Алексеев");
        System.out.println("----------------------------------------");
        musicalShow2.removeActorFromShow(actor2,"Иванов");
        System.out.println("----------------------------------------");
        System.out.println("----------------------------------------");
        musicalShow1.printListOfActors();
        System.out.println("----------------------------------------");
        musicalShow2.printListOfActors();
        System.out.println("----------------------------------------");

        Ballet ballet = new Ballet(musicalShow1,choreographer);
        //ballet.printListOfActors();
        Opera opera = new Opera(musicalShow2,2);
        //opera.printListOfActors();

        ballet.printLibrettoText();
        opera.printLibrettoText();

    }
}
