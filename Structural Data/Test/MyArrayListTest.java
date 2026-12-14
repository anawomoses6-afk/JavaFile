import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class MyArrayListTest {

        private MyArrayList list;

        @BeforeEach
        void setUp() {
            list = new MyArrayList();
        }

        @Test
        void testThatArrayListCanBeCreated() {
            assertNotNull(list);
        }

        @Test
        void testThatArrayListIsEmptyWhenCreated() {
            assertTrue(list.isEmpty());
        }

        @Test
        void testThatItemCanBeAddedToArrayList() {
            list.add(10);

            assertEquals(1, list.size());
        }

        @Test
        void testThatMultipleItemsCanBeAddedToArrayList() {
            list.add(10);
            list.add(20);
            list.add(30);

            assertEquals(3, list.size());
        }

        @Test
        void testThatItemCanBeRetrievedFromArrayList() {
            list.add(10);
            list.add(20);
            list.add(30);

            assertEquals(30, list.get(2));
        }

        @Test
        void testThatItemCanBeRemovedFromArrayList() {
            list.add(10);
            list.add(20);
            list.add(30);

            list.remove(1);

            assertEquals(2, list.size());
        }

        @Test
        void testThatItemCanBeReplacedInArrayList() {
            list.add(10);
            list.add(20);
            list.add(30);

            list.set(1, 50);

            assertEquals(50, list.get(1));
        }

        @Test
        void testThatArrayListCanCheckIfItemExists() {
            list.add(10);
            list.add(20);

            assertTrue(list.contains(10));
        }

        @Test
        void testThatArrayListSizeIsCorrect() {
            list.add(10);
            list.add(20);
            list.add(30);
            list.add(40);

            assertEquals(4, list.size());
        }

        @Test
        void testThatArrayListCanBeCleared() {
            list.add(10);
            list.add(20);

            list.clear();

            assertTrue(list.isEmpty());
            assertEquals(0, list.size());
        }
    }

