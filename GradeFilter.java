import java.util.HashMap;

@FunctionalInterface
interface GradeRule {
    boolean test(int grade);
}

public class GradeFilter {
    public static void main(String[] args) {
        HashMap<String, Integer> grades = new HashMap<>();

        grades.put("Ali", 85);
        grades.put("Leyla", 92);
        grades.put("Murad", 55);
        grades.put("Nigar", 70);
        grades.put("Kamran", 40);

        GradeRule passedGradeRule = grade -> grade >= 50;
        GradeRule excellentGradeRule = grade -> grade >= 85;

        System.out.println("Passed students:");

        grades.forEach((name, grade) -> {
            if (passedGradeRule.test(grade)) {
                System.out.println(name + " -> " + grade);
            }
        });

        System.out.println("\nExcellent students:");

        grades.forEach((name, grade) -> {
            if (excellentGradeRule.test(grade)) {
                System.out.println(name + " -> " + grade);
            }
        });
    }
}