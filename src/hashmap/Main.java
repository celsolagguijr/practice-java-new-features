package hashmap;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String,Integer> persons = new HashMap<>();

        persons.put("Celso",25);
        persons.put("Aldrien",23);


        System.out.println(persons.get("Aldrien"));

    }
}