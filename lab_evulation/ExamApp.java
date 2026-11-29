class ExamException extends Exception {
    public ExamException(String message) {
        super(message);
    }

    public ExamException(String message, Throwable cause) {
        super(message, cause);
    }
}

class InvalidAnswerException extends ExamException {
    public InvalidAnswerException(String message) {
        super(message);
    }

    public InvalidAnswerException(String message, Throwable cause) {
        super(message, cause);
    }
}

class DuplicateAttemptException extends ExamException {
    public DuplicateAttemptException(String message) {
        super(message);
    }

    public DuplicateAttemptException(String message, Throwable cause) {
        super(message, cause);
    }
}

class TimeExpiredException extends ExamException {
    public TimeExpiredException(String message) {
        super(message);
    }

    public TimeExpiredException(String message, Throwable cause) {
        super(message, cause);
    }
}

class Question {
    String questionText;
    String correctAnswer;

    Question(String questionText, String correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }
}

class Student {
    String studentId;
    int idNumber;

    Student(String studentId) throws ExamException {
        this.studentId = studentId;
        this.idNumber = parseStudentId(studentId);
    }

    public static int parseStudentId(String id) throws ExamException {
        try {
            return Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new ExamException("Invalid Student ID!", e);
        }
    }
}

class Exam {
    Question[] questions;
    String[] answers;
    boolean submitted = false;

    Exam() {
        questions = new Question[5];

        questions[0] = new Question("Java is a programming language?", "A");
        questions[1] = new Question("Which is not a Java keyword?", "B");
        questions[2] = new Question("Which method starts Java program?", "C");
        questions[3] = new Question("Java supports OOP?", "A");
        questions[4] = new Question("Which is used for inheritance?", "D");

        answers = new String[5];
    }

    public void submitAnswer(int questionNo, String answer)
            throws InvalidAnswerException {

        if (!answer.matches("[A-Da-d]")) {
            throw new InvalidAnswerException(
                    "Invalid Answer! Only A, B, C or D is allowed."
            );
        }

        answers[questionNo - 1] = answer.toUpperCase();
    }

    public void submitExam(String studentId, int minutesUsed)
            throws ExamException {

        Student student = new Student(studentId);

        if (submitted) {
            throw new DuplicateAttemptException(
                    "Student can attempt the exam only once."
            );
        }

        if (minutesUsed > 30) {
            throw new TimeExpiredException(
                    "Time expired! Exam must finish within 30 minutes."
            );
        }

        submitted = true;

        System.out.println("Student ID: " + student.idNumber);
        System.out.println("Exam submitted successfully!");

        calculateScore();
    }

    public void calculateScore() {
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            if (answers[i] != null &&
                    answers[i].equals(questions[i].correctAnswer)) {
                score++;
            }
        }

        System.out.println("Total Score: " + score + "/5");
    }
}

public class ExamApp {

    static void attempt(String title, Exam exam,
                        String studentId, int minutesUsed,
                        int questionNo, String answer) {

        System.out.println("\n========== " + title + " ==========");

        try {
            if (questionNo != 0) {
                exam.submitAnswer(questionNo, answer);
                System.out.println("Answer submitted: " + answer);
            }

            exam.submitExam(studentId, minutesUsed);

        } catch (InvalidAnswerException e) {
            System.out.println("Invalid Answer: " + e.getMessage());

        } catch (DuplicateAttemptException e) {
            System.out.println("Duplicate Attempt: " + e.getMessage());

        } catch (TimeExpiredException e) {
            System.out.println("Time Error: " + e.getMessage());

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Question Number: " + e.getMessage());

        } catch (ExamException e) {
            System.out.println("Exam Error: " + e.getMessage());

            if (e.getCause() != null) {
                System.out.println("Original Cause: "
                        + e.getCause().getMessage());
            }

        } finally {
            System.out.println("Submission attempt logged.");
        }
    }

    public static void main(String[] args) {

        // Test 1: Successful Exam
        Exam exam1 = new Exam();

        attempt("Test 1: Successful Exam",
                exam1, "12345", 20, 1, "A");

        // Test 2: Invalid Answer
        Exam exam2 = new Exam();

        attempt("Test 2: Invalid Answer",
                exam2, "12346", 20, 1, "X");

        // Test 3: Invalid Question Number
        Exam exam3 = new Exam();

        attempt("Test 3: Invalid Question Number",
                exam3, "12347", 20, 9, "A");

        // Test 4: Invalid Student ID
        Exam exam4 = new Exam();

        attempt("Test 4: Invalid Student ID",
                exam4, "ABC123", 20, 1, "A");

        // Test 5: Duplicate Attempt
        Exam exam5 = new Exam();

        attempt("Test 5: First Attempt",
                exam5, "12348", 20, 1, "A");

        attempt("Test 5: Duplicate Attempt",
                exam5, "12348", 20, 0, "");

        // Test 6: Time Expired
        Exam exam6 = new Exam();

        attempt("Test 6: Time Expired",
                exam6, "12349", 35, 1, "A");
    }
}