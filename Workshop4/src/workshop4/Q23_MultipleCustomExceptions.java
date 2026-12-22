
package workshop4;

class InvalidAge extends Exception {
    InvalidAge(String msg) {
        super(msg);
    }
}

class InvalidMarks extends Exception {
    InvalidMarks(String msg) {
        super(msg);
    }
}

public class Q23_MultipleCustomExceptions {

    static void validate(int age, int marks)
            throws InvalidAge, InvalidMarks {

        if (age < 18) {
            throw new InvalidAge("Age must be 18 or above.");
        }

        if (marks < 0 || marks > 100) {
            throw new InvalidMarks("Marks must be between 0 and 100.");
        }

        System.out.println("Validation successful.");
    }

    public static void main(String[] args) {

        try {
            validate(20, 120);

        } catch (InvalidAge e) {
            System.out.println("Age error: " + e.getMessage());

        } catch (InvalidMarks e) {
            System.out.println("Marks error: " + e.getMessage());
        }
    }
}
