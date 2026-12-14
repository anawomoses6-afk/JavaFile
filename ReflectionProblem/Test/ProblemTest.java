package Reflection;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProblemTest {

    @Test
    public void testThatProblemCanBeCreated() {
        Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

        assertNotNull(problem);
    }

    @Test
    public void testThatProblemHasAName() {
        Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

        assertEquals("School fees", problem.getName());
    }

    @Test
    public void testThatProblemHasAType() {
        Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

        assertEquals(ProblemType.FINANCIAL, problem.getType());
    }

    @Test
    public void testThatNewProblemIsNotSolved() {
        Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

        assertFalse(problem.isSolved());
    }

    @Test
    public void testThatProblemCanBeMarkedAsSolved() {
        Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

        problem.solve();

        assertTrue(problem.isSolved());
    }
}