public class Main
{
    public static void main(String agrs[])
    {
        QuestionService service = new QuestionService(5);
        service.playQuiz();
        service.displayScore();
    }
}