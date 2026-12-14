import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

    private Stack stack;

    @BeforeEach
    void setUp() {
        stack = new Stack();
    }

    @Test
    void testThatStackCanBeCreated() {
        assertNotNull(stack);
    }

    @Test
    void testThatStackIsEmptyWhenCreated() {
        assertTrue(stack.isEmpty());
    }

    @Test
    void testThatItemCanBeAddedToStack() {
        stack.push(10);

        assertEquals(1, stack.size());
    }

    @Test
    void testThatMultipleItemsCanBeAddedToStack() {
        stack.push(10);
        stack.push(20);

        assertEquals(2, stack.size());
    }

    @Test
    void testThatLastItemAddedIsRemovedFirst() {
        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.pop());
    }

    @Test
    void testThatPeekReturnsTopItemWithoutRemovingIt() {
        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.peek());
        assertEquals(2, stack.size());
    }

    @Test
    void testThatStackSizeIsCorrect() {
        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(3, stack.size());
    }

    @Test
    void testThatStackSizeIsZeroWhenEmpty() {

        assertEquals(0, stack.size());
    }


    @Test
    void testThatPopThrowsExceptionWhenStackIsEmpty() {
        assertThrows(IllegalStateException.class, () -> stack.pop());
    }

    @Test
    void testThatPeekThrowsExceptionWhenStackIsEmpty() {
        assertThrows(IllegalStateException.class, () -> stack.peek());
    }
}