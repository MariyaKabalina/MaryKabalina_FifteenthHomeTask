import java.util.HashSet;

public class PracticeMain {
    public static void main(String[] args) {
        HashSet<PracticePerson> persons = new HashSet<>();
        PracticePerson one = new PracticePerson("Ashley", 17);
        PracticePerson two = new PracticePerson("Alex", 22);
        PracticePerson three = new PracticePerson("Margarett", 38);

        persons.add(one);
        persons.add(two);
        persons.add(three);

        System.out.println("Все объекты коллекции");
        for (PracticePerson person: persons) {
            System.out.println(person);
        }

        persons.remove(one);
        persons.remove(three);
        boolean contains = persons.contains(two);

        System.out.println(persons);
        System.out.println(contains);

    }
}
