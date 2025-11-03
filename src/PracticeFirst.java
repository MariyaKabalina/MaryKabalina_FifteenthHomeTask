import java.util.ArrayList;

public class PracticeFirst {
    public static void main(String[] args) {
        ArrayList<String> countries = new ArrayList<>();
        countries.add("Dominican Republic");
        countries.add("Canada");
        countries.add("German");
        countries.set(1, "USA");
        countries.remove(1);
        countries.remove("German");
        System.out.println(countries.indexOf("Dominican Republic"));
        System.out.println(countries);
        System.out.println(countries.isEmpty());
        System.out.println(countries.contains("USA"));
    }
}
