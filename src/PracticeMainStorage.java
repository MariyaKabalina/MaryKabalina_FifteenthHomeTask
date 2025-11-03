public class PracticeMainStorage {
    public static void main(String[] args) {
        PracticeStorage<String> stringStorage = new PracticeStorage<>();
        stringStorage.setItems("Abracadabra");
        System.out.println(stringStorage.getItems());

        PracticeStorage<Integer> integerPracticeStorage = new PracticeStorage<>();
        integerPracticeStorage.setItems(15);
        System.out.println(integerPracticeStorage.getItems());

        PracticeStorage<Double> doublePracticeStorage = new PracticeStorage<>();
        doublePracticeStorage.setItems(25.5);
        System.out.println(doublePracticeStorage.getItems());

    }
}
