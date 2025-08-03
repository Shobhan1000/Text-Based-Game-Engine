package gameobjects;

public class Zombie {
    private String name; //The name of the zombie
    private String riddle1; //The first riddle
    private String answer1; //The answer to the first riddle
    private boolean solved1; //Whether the first riddle has been solved
    private String riddle2; //The second riddle
    private String answer2; //The answer to the second riddle
    private boolean solved2; //Whether the second riddle has been solved
    private String riddle3; //The third riddle
    private String answer3; //The answer to the third riddle
    private boolean solved3; //Whether the third riddle has been solved

    //Constructor to initialize a Zombie object with name, riddles, answers, and solved statuses
    public Zombie(String name, String riddle1, String answer1, boolean solved1, String riddle2, String answer2, boolean solved2, String riddle3, String answer3, boolean solved3){
        this.name = name; //Set the zombie's name
        this.riddle1 = riddle1; //Set the first riddle
        this.answer1 = answer1; //Set the answer to the first riddle
        this.solved1 = solved1; //Set the solved status for the first riddle
        this.riddle2 = riddle2; //Set the second riddle
        this.answer2 = answer2; //Set the answer to the second riddle
        this.solved2 = solved2; //Set the solved status for the second riddle
        this.riddle3 = riddle3; //Set the third riddle
        this.answer3 = answer3; //Set the answer to the third riddle
        this.solved3 = solved3; //Set the solved status for the third riddle
    }

    //Returns a greeting message from the zombie along with a prompt to start the riddles
    public String getName(){
        return "Hi, my name is " + name + " and I am a Zombie. To get past me, you must solve 3 riddles. To get started type 'fight zombie' ";
    }

    //Get the first riddle
    public String getRiddle1(){
        return riddle1;
    }

    //Get the answer to the first riddle
    public String getAnswer1(){
        return answer1;
    }

    //Check if the first riddle has been solved
    public boolean getSolved1(){
        return solved1;
    }

    //Set the solved status for the first riddle
    public void setSolved1(boolean solved){
        solved1 = solved;
    }

    //Get the second riddle
    public String getRiddle2(){
        return riddle2;
    }

    //Get the answer to the second riddle
    public String getAnswer2(){
        return answer2;
    }

    //Check if the second riddle has been solved
    public boolean getSolved2(){
        return solved2;
    }

    //Set the solved status for the second riddle
    public void setSolved2(boolean solved){
        solved2 = solved;
    }

    //Get the third riddle
    public String getRiddle3(){
        return riddle3;
    }

    //Get the answer to the third riddle
    public String getAnswer3(){
        return answer3;
    }

    //Check if the third riddle has been solved
    public boolean getSolved3(){
        return solved3;
    }

    //Set the solved status for the third riddle
    public void setSolved3(boolean solved){
        solved3 = solved;
    }
}