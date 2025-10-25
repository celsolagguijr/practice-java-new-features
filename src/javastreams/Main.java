package javastreams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class Main {

    public static <T> void print(List<T> people){
        for (T person : people)
          System.out.println(person.toString());

    }

    public static void main(String[] args) {

        List<Person> people = new ArrayList<Person>();

        people.add(new Person("Celso",26,"Programmer"));
        people.add(new Person("Aldrien",23,"Admin Assistant"));
        people.add(new Person("Maribel",54,"Maintenance"));
        people.add(new Person("Celso",52,"Maintenance"));
        people.add(new Person("Janine",21,"Teacher"));
        people.add(new Person("Hervey",10,"N/A"));

        List<Person> personsWithLessThanAgeOf26SortedByAge = people.stream()
                .filter(p->p.getAge() < 25)
                .sorted(Comparator.comparing(p -> p.getAge()))
                .toList();

        print(personsWithLessThanAgeOf26SortedByAge);

        System.out.println("_______________");

        List<PersonOccupation> personOccupation = people.stream()
                .map(p ->  new PersonOccupation(p.getName(),p.getOccupation()))
                .toList();

        print(personOccupation);
    }
}
