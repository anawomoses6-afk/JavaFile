import java.util.ArrayList;
import java.util.List;

    public class MyArrayList {

        private List<Integer> elements;

        public MyArrayList() {
            elements = new ArrayList<>();
        }

        public void add(int item) {
            elements.add(item);
        }

        public int get(int index) {
            return elements.get(index);
        }

        public void set(int index, int item) {
            elements.set(index, item);
        }

        public int remove(int index) {
            return elements.remove(index);
        }

        public boolean contains(int item) {
            return elements.contains(item);
        }

        public int size() {
            return elements.size();
        }

        public boolean isEmpty() {
            return elements.isEmpty();
        }

        public void clear() {
            elements.clear();
        }
    }

