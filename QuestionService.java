import java.util.Scanner;

public class QuestionService
{
    private Question questions[];
    private String selection[] = new String[5];
    private int score = 0;

    QuestionService(int n)
    {
        questions = new Question[5];
        questions[0] = new Question(1, "Name?", new String[] {"a", "b", "c", "d"}, "a");
        questions[1] = new Question(2, "Age?", new String[] {"a", "b", "c", "d"}, "c");
        questions[2] = new Question(3, "Class?", new String[] {"a", "b", "c", "d"}, "b");
        questions[3] = new Question(4, "Course?", new String[] {"a", "b", "c", "d"}, "d");
        questions[4] = new Question(5, "CGPA?", new String[] {"a", "b", "c", "d"}, "c");
    }

    void playQuiz()
    {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++)
        {
            System.out.println("Question no: " + questions[i].getId());
            System.out.println("Question: " + questions[i].getQuestion());
            String [] options = questions[i].getOpt();
            System.out.println("Options: ");
            for (int j = 0; j < 4; j++)
            {
                System.out.println(options[j]);
            }
            selection[i] = sc.nextLine();
            System.out.println("Your answer is: " + selection[i]);
            if (selection[i].equals(questions[i].getAnswer())) score++;
        }
        sc.close();
    }

    void displayScore()
    {
        System.out.println("Your score is: " + score);
    }
}