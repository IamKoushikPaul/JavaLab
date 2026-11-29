package lab_evulation;

public class OnlineExaminationSystem {
    static void attempt(String title,Exam exam,
                        String studentId, int minutesUsed,
                        int questionNo, String answer) {
                            System.out.println("\n"+ title + "");

                            try{
                                if(questionNo !=0){
                                    exam.submitAnswer(questionNo, answer);
                                    System.out.println("Answer submitted for question:"+answer);
                                }
                                exam.submitExam(studentId, minutesUsed);
                            }catch(InvalidAnswerException e){
                                System.out.println("Invalid Answer: " + e.getMessage());
                           
                            }catch(DuplicateAttemptException e){
                                System.out.println("Duplicate Attempt: " + e.getMessage());
                            }catch(TimeExceededException e){
                                System.out.println("Time Error: " + e.getMessage());
                            }catch(ArrayIndexOutOfBoundsException e){
                                System.out.println("Invalid Question Number: " + e.getMessage());
                            }catch(ExamException e){
                                System.out.println("Exam Error: " + e.getMessage());
                             if (e.getCause() != null) {
                System.out.println("Original Cause: "
                        + e.getCause().getMessage());
            } } finally {
                                System.out.println("Attempt completed for student: " + studentId);
                            }


        public static void main(String[] args) {
            Exam exam = new Exam(5, 30); // 5 questions, 30 minutes

            // Valid attempt
            attempt("Valid Attempt", exam, "S001", 25, 1, "A");

            // Invalid answer
            attempt("Invalid Answer Attempt", exam, "S002", 20, 2, "E");

            // Duplicate attempt
            attempt("Duplicate Attempt", exam, "S001", 15, 3, "B");

            // Time exceeded
            attempt("Time Exceeded Attempt", exam, "S003", 35, 4, "C");

            // Invalid question number
            attempt("Invalid Question Number Attempt", exam, "S004", 10, 6, "D");
    
}
}