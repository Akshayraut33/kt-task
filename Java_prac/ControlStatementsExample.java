public class ControlStatementsExample {

    public static void main(String[] args) {

        int num = 10;

        // ----- Selection Statements -----

        // if-else
        if (num > 0) {
            System.out.println("Number is positive");
        } else {
            System.out.println("Number is negative");
        }

        // else-if ladder
        int marks = 85;
        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else {
            System.out.println("Grade C");
        }

        // switch
        int day = 3;
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            default -> System.out.println("Other day");
        }

        // ----- Looping Statements -----

        // for loop
        for (int i = 1; i <= 3; i++) {
            System.out.println("For Loop: " + i);
        }

        // while loop
        int count = 1;
        while (count <= 3) {
            System.out.println("While Loop: " + count);
            count++;
        }

        // do-while loop
        int k = 1;
        do {
            System.out.println("Do-While Loop: " + k);
            k++;
        } while (k <= 3);

        // ----- Jump Statements -----

        // break
        for (int i = 1; i <= 5; i++) {
            if (i == 3) break;
            System.out.println("Break Example: " + i);
        }

        // continue
        for (int i = 1; i <= 5; i++) {
            if (i == 3) continue;
            System.out.println("Continue Example: " + i);
        }
    }
}
