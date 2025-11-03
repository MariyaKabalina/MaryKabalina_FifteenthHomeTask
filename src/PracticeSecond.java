import java.util.LinkedList;

public class PracticeSecond {
    public static void main(String[] args) {
        LinkedList<String> countries = new LinkedList<>();
        countries.addFirst("Dominican Republic");
        countries.addFirst("Canada");
        countries.addLast("China");
        countries.addLast("Japan");
        countries.removeFirst();
        countries.removeLast();
        System.out.println(countries.getFirst());
        System.out.println(countries.getLast());
        System.out.println(countries);
    }
}
