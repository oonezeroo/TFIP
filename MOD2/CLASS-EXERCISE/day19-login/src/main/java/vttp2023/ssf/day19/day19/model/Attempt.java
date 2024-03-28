package vttp2023.ssf.day19.day19.model;

import java.security.SecureRandom;
import java.util.Random;

public class Attempt {

    private int attempt;

    private boolean captcha;

    private int operand1;

    private int operand2;

    

    public Attempt() {
        this.attempt = 0;
        this.captcha = true;
        this.operand1 = 0;
        this.operand2 = 0;
    }   
    
    public int generateRanNum(){
        Random random = new SecureRandom();
        int operand = random.nextInt(11);
        return operand;
    }

    public Attempt(int attempt, boolean captcha) {
        this.attempt = attempt;
        this.captcha = true;
    }

    public int getAttempt() {
        return this.attempt;
    }

  
    public boolean isCaptcha() {
        return captcha;
    }

    public void setCaptcha(boolean captcha) {
        this.captcha = captcha;
    }

    public int getOperand1() {
        return operand1;
    }

    public int setOperand1(int operand1) {
        return this.operand1 = operand1;
    }

    public int getOperand2() {
        return operand2;
    }

    public int setOperand2(int operand2) {
        return this.operand2 = operand2;
    }

    public void setAttempt(int attempt) {
        this.attempt = attempt;
    }



    
}
