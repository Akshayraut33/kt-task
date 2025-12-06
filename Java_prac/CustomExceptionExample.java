// Creating our own exception
class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) {
        super(msg);
    }
}

public class CustomExceptionExample {
    static void validateMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        } else {
            System.out.println("Valid marks");
        }
    }

    public static void main(String[] args) {
        try {
            validateMarks(150); // invalid
        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
