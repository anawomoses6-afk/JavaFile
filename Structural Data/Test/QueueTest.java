import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QueueTest {

    private Queue queue;

    @BeforeEach
    void setUp() {
        queue = new Queue();
    }

    @Test
    void testThatQueueCanBeCreated() {
        assertNotNull(queue);
    }

    @Test
    void testThatQueueIsEmptyWhenCreated() {
        assertTrue(queue.isEmpty());
    }

    @Test
    void testThatItemCanBeAddedToQueue() {
        queue.enqueue(10);
        assertEquals(1, queue.size());
    }

    @Test
    void testThatMultipleItemsCanBeAddedToQueue() {
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(3, queue.size());
    }

    @Test
    void testThatFirstItemAddedIsRemovedFirst() {
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(10, queue.dequeue());
    }

    @Test
    void testThatPeekReturnsFirstItemWithoutRemovingIt() {
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(10, queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    void testThatQueueSizeIsCorrect() {
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(2, queue.size());
    }

    @Test
    void testThatQueueSizeIsZeroWhenEmpty() {
        assertEquals(0, queue.size());
    }

    @Test
    void testThatDequeueThrowsExceptionWhenQueueIsEmpty() {
        assertThrows(IllegalStateException.class, () -> queue.dequeue());
    }

    @Test
    void testThatPeekThrowsExceptionWhenQueueIsEmpty() {
        assertThrows(IllegalStateException.class, () -> queue.peek());
    }
}