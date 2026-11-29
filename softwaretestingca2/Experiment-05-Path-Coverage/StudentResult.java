public class StudentResult {
    public static String computeResult(int marks, boolean attended) {
        if (marks < 0 || marks > 100) return "Invalid";
        if (marks < 40) return "Fail";
        if (marks < 60) {
            if (attended) return "Pass";
            else return "Fail (attendance)";
        }
        if (marks < 80) return "Merit";
        return "Distinction";
    }
    public static void main(String[] args) {
        int[] marks = {-1, 30, 55, 55, 70, 85};
        boolean[] attendance = {true, true, true, false, true, true};
        for (int i = 0; i < marks.length; i++)
            System.out.printf("marks=%d attended=%b -> %s%n", marks[i],
                attendance[i], computeResult(marks[i], attendance[i]));
    }
}
