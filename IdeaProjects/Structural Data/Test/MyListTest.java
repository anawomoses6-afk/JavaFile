import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class MyListTest {

        private MyList list;

        @BeforeEach
        void setUp() {
            list = new MyList();
        }

        @Test
        void testThatListCanBeCreated() {
            assertNotNull(list);
        }

        @Test
        void testThatListIsEmptyWhenCreated() {
            assertTrue(list.isEmpty());
        }

        @Test
        void testThatItemCanBeAddedToList() {
            list.add(10);

            assertEquals(1, list.size());
        }

        @Test
        void testThatMultipleItemsCanBeAddedToList() {
            list.add(10);
            list.add(20);
            list.add(30);

            assertEquals(3, list.size());
        }

        @Test
        void testThatItemCanBeRetrievedFromList() {
            list.add(10);
            list.add(20);
            list.add(30);

            assertEquals(30, list.get(2));
        }

        @Test
        void testThatItemCanBeRemovedFromList() {
            list.add(10);
            list.add(20);
            list.add(30);

            list.remove(1);

            assertEquals(2, list.size());
        }

        @Test
        void testThatItemCanBeReplacedInList() {
            list.add(10);
            list.add(20);
            list.add(30);

            list.set(1, 50);

            assertEquals(50, list.get(1));
        }

        @Test
        void testThatListCanCheckIfItemExists() {
            list.add(10);
            list.add(20);

            assertTrue(list.contains(10));
        }

        @Test
        void testThatListSizeIsCorrect() {
            list.add(10);
            list.add(20);
            list.add(30);
            list.add(40);

            assertEquals(4, list.size());
        }

        @Test
        void testThatListCanBeCleared() {
            list.add(20);
            list.clear();

            assertTrue(list.isEmpty());
            assertEquals(0, list.size());
        }
    }

