public class MainAnimals {
    public static void main(String[] args) {
        Animals animals = new Animals();
        animals.addAnimal("Dog");
        animals.addAnimal("Cat");
        animals.deleteAnimal();
        animals.print();
    }
}
