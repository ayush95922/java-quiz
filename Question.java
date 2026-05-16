public class Question
{
    private int id;
    private String question;
    private String opt[];
    private String answer;

    Question(int id, String Question, String opt[], String answer)
    {
        this.id = id;
        this.question = Question;
        this.opt = opt;
        this.answer = answer;
    }

    public int getId() 
    {
        return id;
    }

    public void setId(int id) 
    {
        this.id = id;
    }

    public String getQuestion() 
    {
        return question;
    }

    public void setQuestion(String question) 
    {
        this.question = question;
    }

    public String[] getOpt()
    {
        return opt;
    }

    public void setOpt(String[] opt) 
    {
        this.opt = opt;
    }

    public void setOpt(String opt1, String opt2, String opt3, String opt4)
    {
        this.opt = new String[] {opt1, opt2, opt3, opt4};
    }

    public String getAnswer() 
    {
        return answer;
    }

    public void setAnswer(String answer) 
    {
        this.answer = answer;
    }

    public String toString()
    {
        return "Question: " + question + "\n" + "Opt:\n" + "Opt1: " + opt[0] + "\nOpt2: " + opt[1] + "\nOpt3: " + opt[2] + "\nOpt4: " + opt[3];
    }
}