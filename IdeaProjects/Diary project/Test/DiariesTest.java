import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {

    @Test
    public void testThatDiariesCanBeCreated() {
        Diaries diaries = new Diaries();
        assert(diaries);
    }

    @Test
    public void testThatDiariesCanBeAdded(){
        Diaries diaries = new Diaries();
        diaries.add("Moses", "1234");
        Diary result = diaries.findByUsername("Moses");

        assertNotNull(result);
    }

    @Test
    public void testThatDiaryCanBeFoundByUserName() {
        Diaries diaries = new Diaries();
        diaries.add("Moses", "1234");
        Diary result = diaries.findByUserName("Moses");

        assertNotNull(result);
        assertEquals("Moses", result.getOwnerName());

    }

    @Test
    public void testThatDiaryUserNameDoesNotExist(){
        Diaries diaries = new Diaries();
        diaries.add("Moses", "1234");
        Diaries result = diaries.findByUserName("John");

        assertNull(result);
    }

    @Test
    public void testThatDiaryCannotBeFoundWithUnknownUsername() {
        Diaries diaries = new Diaries();

        diaries.add("Moses", "1234");

        Diary result = diaries.findByUsername("John");

        assertNull(result);
    }

    @Test
    public void testThatDiaryCanBeDeleted() {
        Diaries diaries = new Diaries();
        diaries.add("Moses", "1234");
        diaries.delete("Moses", "1234");
        diaries.add("Moses", "1234");

        diaries.delete("Moses", "1234");

        Diary result = diaries.findByUsername("Moses");

        assertNull(result);
    }

    @Test
    public void testThatDiaryCannotBeDeletedWithWrongPassword() {
        Diaries diaries = new Diaries();

        diaries.add("Moses", "1234");

        diaries.delete("Moses", "0000");

        Diary result = diaries.findByUsername("Moses");

        assertNotNull(result);
    }

}

