package Reflection;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class PersonTest {

    @Test
    public void testThatPersonCanBeCreated() {
        Person person = new Person();

        assertNotNull(person);
    }

    @Test
    public void testThatPersonCanAddProblem() {
        Person person = new Person();

        Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

        person.addProblem(problem);

        assertEquals(1, person.getProblems().size());
    }

    @Test
    public void testThatPersonCanHaveMultipleProblems() {
        Person person = new Person();

        Problem problem1 = new Problem("School fees", ProblemType.FINANCIAL);
        Problem problem2 = new Problem("Learn Java", ProblemType.TECHNICAL);

        person.addProblem(problem1);
        person.addProblem(problem2);

        assertEquals(2, person.getProblems().size());
    }

    @Test
    public void testThatPersonCanSolveProblem() {
        Person person = new Person();

        Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

        person.addProblem(problem);
        person.solveProblem(problem);

        assertTrue(problem.isSolved());
    }

    @Test
    public void testThatPersonCanRecountUnsolvedProblems() {
        Person person = new Person();

        Problem problem1 = new Problem("School fees", ProblemType.FINANCIAL);
        Problem problem2 = new Problem("Learn Java", ProblemType.TECHNICAL);

        person.addProblem(problem1);
        person.addProblem(problem2);

        person.solveProblem(problem1);

        assertEquals(1, person.recountUnsolvedProblems().size());
    }

    @Test
    public void testThatRecountReturnsOnlyUnsolvedProblems() {
        Person person = new Person();

        Problem problem1 = new Problem("School fees", ProblemType.FINANCIAL);
        Problem problem2 = new Problem("Learn Java", ProblemType.TECHNICAL);

        person.addProblem(problem1);
        person.addProblem(problem2);

        person.solveProblem(problem1);

        assertTrue(person.recountUnsolvedProblems().contains(problem2));
        assertFalse(person.recountUnsolvedProblems().contains(problem1));
    }
}