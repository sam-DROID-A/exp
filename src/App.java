public class App {
    public static void main(String[] args) {
        // Data types and variables
        String name = "Sam";
        int age = 20;
        double gpa = 3.5;
        boolean isStudent = true;
        System.out.println(name + ", " + age + ", " + gpa + ", " + isStudent);

        // Operators
        int a = 10, b = 3;
        System.out.println("a + b = " + (a + b));
        System.out.println("a % b = " + (a % b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a > 5 && b < 5: " + (a > 5 && b < 5));
        a += 5;
        System.out.println("a after += 5: " + a);

        // Control structures
        if (age >= 18) {
            System.out.println("Adult");
        } else {
            System.out.println("Minor");
        }

        int day = 2;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            default: System.out.println("Other day");
        }

        // Loops
        for (int i = 1; i <= 3; i++) {
            System.out.println("for: " + i);
        }
        int n = 1;
        while (n <= 3) {
            System.out.println("while: " + n);
            n++;
        }
        int m = 1;
        do {
            System.out.println("do-while: " + m);
            m++;
        } while (m <= 3);

        // Arrays
        int[] scores = {70, 85, 90};
        int total = 0;
        for (int s : scores) {
            total += s;
        }
        System.out.println("Average: " + (double) total / scores.length);
    }
}
