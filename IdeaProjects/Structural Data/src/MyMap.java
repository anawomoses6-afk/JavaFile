import java.util.HashMap;
import java.util.Map;

    public class MyMap {

                                                                        private Map<String, String> elements;


        public MyMap() {

            elements = new HashMap<>();
        }
        public void put(String key, String value) {
            elements.put(key, value);
        }

        public String get(String key) {
            return elements.get(key);
        }
        public String remove(String key) {
            return elements.remove(key);
        }

        public boolean containsKey(String key) {
            return elements.containsKey(key);
        }

        public boolean containsValue(String value) {
            return elements.containsValue(value);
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

