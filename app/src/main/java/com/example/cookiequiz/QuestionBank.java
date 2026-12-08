package com.example.cookiequiz;

import java.util.ArrayList;
import java.util.List;

public class QuestionBank {

    private static List<QuestionList> set1_questions(){
        final List<QuestionList> questionsList = new ArrayList<>();

        final QuestionList question1 = new QuestionList("What is the smallest independent country in the world by area?", "Vatican City", "Monaco", "San Marino", "Liechtenstein", "Vatican City");
        final QuestionList question2 = new QuestionList("Which chemical element has the atomic number 79?", "Silver", "Copper", "Gold", "Platinum", "Gold");
        final QuestionList question3 = new QuestionList("In which year did the Berlin Wall fall?", "1987", "1989", "1991", "1985", "1989");
        final QuestionList question4 = new QuestionList("Who wrote the novel One Hundred Years of Solitude?", "Isabel Allende", "Jorge Luis Borges", "Mario Vargas Llosa", "Gabriel García Márquez", "Gabriel García Márquez");
        final QuestionList question5 = new QuestionList("Which planet in our solar system has the shortest day, rotating once every 10 hours?", "Jupiter", "Mars", "Mercury", "Saturn", "Jupiter");

        questionsList.add(question1);
        questionsList.add(question2);
        questionsList.add(question3);
        questionsList.add(question4);
        questionsList.add(question5);

        return questionsList;
    }

    public static List<QuestionList> getQuestions(){
        return set1_questions();
    }
}
