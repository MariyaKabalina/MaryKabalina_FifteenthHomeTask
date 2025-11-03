import java.util.LinkedList;

public class Animals {
    private LinkedList<String> animals;

    public Animals() {
        animals = new LinkedList<>();
    }

    public void addAnimal(String animal) {
        animals.addFirst(animal);
    }

    public String deleteAnimal() {
        if (animals.isEmpty()) {
            return null;
        } else {
            return animals.removeLast();
        }
    }

    public void print() {
        System.out.println(animals);
    }
}

