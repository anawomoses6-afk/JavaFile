package Reflection;

import java.util.ArrayList;
import java.util.List;

public class Person {

    private List<Problem> problems = new ArrayList<>();
    public void addProblem(Problem problem) {
        problems.add(problem);
    }

    public List<Problem> getProblems() {
        return problems;
    }

    public void solveProblem(Problem problem) {
        if (problems.contains(problem)) {
            problem.solve();
        }
    }

    public List<Problem> recountUnsolvedProblems() {

        List<Problem> unsolvedProblems = new ArrayList<>();

        for (Problem problem : problems) {
            if (!problem.isSolved()) {
                unsolvedProblems.add(problem);
            }
        }

        return unsolvedProblems;
    }
}