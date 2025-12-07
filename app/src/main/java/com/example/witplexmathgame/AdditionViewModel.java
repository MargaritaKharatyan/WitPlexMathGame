package com.example.witplexmathgame;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.Random;

public class AdditionViewModel extends ViewModel {

    private final MutableLiveData<String> num1 = new MutableLiveData<>();
    private final MutableLiveData<String> num2 = new MutableLiveData<>();
    private final MutableLiveData<String> score = new MutableLiveData<>();

    private int n1, n2;
    private int currentScore = 0;
    private final Random random = new Random();

    public LiveData<String> getNum1() {
        return num1;
    }

    public LiveData<String> getNum2() {
        return num2;
    }

    public LiveData<String> getScore() {
        return score;
    }

    public AdditionViewModel() {
        score.setValue("Score: " + currentScore);
        generateNewTask();
    }

    public void generateNewTask() {
        n1 = random.nextInt(50) + 1;
        n2 = random.nextInt(50) + 1;

        String s1 = String.valueOf(n1);
        String s2 = String.valueOf(n2);

        int maxLen = Math.max(s1.length(), s2.length());

        num1.setValue("   " + String.format("%" + maxLen + "s", s1));

        num2.setValue(" " + String.format("%" + maxLen + "s", s2));
    }

    public boolean checkAnswer(int userAnswer) {
        int correct = n1 + n2;

        if (userAnswer == correct) {
            currentScore++;
            score.setValue("Score: " + currentScore);

            generateNewTask();
            return true;
        }

        return false;
    }
}