public class PracticeStorage<T> {
    private T items;

    public PracticeStorage() {
        this.items = null;
    }
    public PracticeStorage(T items) {
        this.items = items;
    }

    public T getItems(){
        return items;
    }

    public void setItems(T items) {
        this.items = items;
    }
}
