Problem Statement 12:

12. Online Examination System: Develop a Java program to conduct a simple online test. Create classes for different types of questions (MCQ, True/False). Use inheritance and polymorphism to evaluate answers. Apply exception handling to manage invalid inputs during the test. 

Code:

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

abstract class Question {
    protected String questionText;
    protected String correctAnswer;

    public Question(String questionText, String correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer.toUpperCase();
    }

    public abstract void displayQuestion();
    
    public abstract boolean evaluateAnswer(String answer) throws InvalidInputException;
    
    public String getCorrectAnswer() {
        return correctAnswer;
    }
}

class MultipleChoiceQuestion extends Question {
    private String[] options;

    public MultipleChoiceQuestion(String questionText, String[] options, String correctAnswer) {
        super(questionText, correctAnswer);
        this.options = options;
    }

    @Override
    public void displayQuestion() {
        System.out.println("\n" + questionText);
        for (String option : options) {
            System.out.println(option);
        }
    }

    @Override
    public boolean evaluateAnswer(String answer) throws InvalidInputException {
        answer = answer.trim().toUpperCase();
        if (!answer.matches("[A-D]")) {
            throw new InvalidInputException("Invalid input. Please enter A, B, C, or D.");
        }
        return answer.equals(correctAnswer);
    }
}

class TrueFalseQuestion extends Question {

    public TrueFalseQuestion(String questionText, String correctAnswer) {
        super(questionText, correctAnswer);
    }

    @Override
    public void displayQuestion() {
        System.out.println("\n" + questionText + " (Enter T for True, F for False)");
    }

    @Override
    public boolean evaluateAnswer(String answer) throws InvalidInputException {
        answer = answer.trim().toUpperCase();
        if (!answer.equals("T") && !answer.equals("F") && !answer.equals("TRUE") && !answer.equals("FALSE")) {
            throw new InvalidInputException("Invalid input. Please enter True (T) or False (F).");
        }
        
        String normalizedAnswer = answer.substring(0, 1);
        String normalizedCorrect = correctAnswer.substring(0, 1);
        
        return normalizedAnswer.equals(normalizedCorrect);
    }
}

public class OnlineExaminationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Question> examPaper = new ArrayList<>();

        examPaper.add(new MultipleChoiceQuestion(
                "What is the size of an int variable in Java?",
                new String[]{"A. 8 bit", "B. 16 bit", "C. 32 bit", "D. 64 bit"},
                "C"
        ));

        examPaper.add(new TrueFalseQuestion(
                "Java is a strictly procedural programming language.",
                "F"
        ));

        examPaper.add(new MultipleChoiceQuestion(
                "Which keyword is used to implement an interface?",
                new String[]{"A. extends", "B. implements", "C. inherits", "D. instanceOf"},
                "B"
        ));

        examPaper.add(new TrueFalseQuestion(
                "String objects in Java are immutable.",
                "T"
        ));

        System.out.println("--- Welcome to the Java Online Examination ---");
        int score = 0;

        for (int i = 0; i < examPaper.size(); i++) {
            Question currentQuestion = examPaper.get(i);
            boolean validInputReceived = false;

            System.out.print("\nQuestion " + (i + 1) + ":");
            
            while (!validInputReceived) {
                currentQuestion.displayQuestion();
                System.out.print("Your answer: ");
                String userAnswer = scanner.nextLine();

                try {
                    boolean isCorrect = currentQuestion.evaluateAnswer(userAnswer);
                    
                    if (isCorrect) {
                        System.out.println("Correct!");
                        score++;
                    } else {
                        System.out.println("Incorrect. The correct answer was: " + currentQuestion.getCorrectAnswer());
                    }
                    validInputReceived = true; 
                    
                } catch (InvalidInputException e) {
                    System.out.println(">> ERROR: " + e.getMessage());
                    System.out.println(">> Please try again.");
                }
            }
        }

        System.out.println("\n--- Exam Finished ---");
        System.out.println("Your total score: " + score + " out of " + examPaper.size());
        scanner.close();
    }
}
 

