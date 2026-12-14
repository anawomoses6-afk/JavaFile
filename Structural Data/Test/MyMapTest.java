import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class MyMapTest {

        private MyMap map;

        @BeforeEach
        void setUp() {
            map = new MyMap();
        }

        @Test
        void testThatMapCanBeCreated() {
            assertNotNull(map);
        }

        @Test
        void testThatMapIsEmptyWhenCreated() {
            assertTrue(map.isEmpty());
        }

        @Test
        void testThatItemCanBeAddedToMap() {
            map.put("Name", "John");

            assertEquals(1, map.size());
        }

        @Test
        void testThatMultipleItemsCanBeAddedToMap() {
            map.put("Name", "John");
            map.put("Age", "22");
            map.put("Country", "Nigeria");

            assertEquals(3, map.size());
        }

        @Test
        void testThatValueCanBeRetrievedUsingKey() {
            map.put("Name", "John");

            assertEquals("John", map.get("Name"));
        }

        @Test
        void testThatItemCanBeRemovedFromMap() {
            map.put("Name", "John");
            map.put("Age", "22");

            map.remove("Name");

            assertEquals(1, map.size());
        }

        @Test
        void testThatMapCanCheckIfKeyExists() {
            map.put("Name", "John");

            assertTrue(map.containsKey("Name"));
        }

        @Test
        void testThatMapCanCheckIfValueExists() {
            map.put("Name", "John");

            assertTrue(map.containsValue("John"));
        }

        @Test
        void testThatMapSizeIsCorrect() {
            map.put("Name", "John");
            map.put("Age", "22");
            map.put("Country", "Nigeria");

            assertEquals(3, map.size());
        }

        @Test
        void testThatMapCanBeCleared() {
            map.put("Name", "John");
            map.put("Age", "22");

            map.clear();

            assertTrue(map.isEmpty());
            assertEquals(0, map.size());
        }
    }

