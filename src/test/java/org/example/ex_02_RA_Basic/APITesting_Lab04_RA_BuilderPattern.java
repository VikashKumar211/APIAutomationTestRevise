package org.example.ex_02_RA_Basic;

public class APITesting_Lab04_RA_BuilderPattern {
    //BuildPattern
    public APITesting_Lab04_RA_BuilderPattern step1(){
        System.out.println("step1");
        return this;
    }

    public APITesting_Lab04_RA_BuilderPattern step2(){
        System.out.println("step2");
        return this;
    }

    public APITesting_Lab04_RA_BuilderPattern step3(String name){
        System.out.println("Step3");
        return this;

    }

    public static void main(String[] args) {
        APITesting_Lab04_RA_BuilderPattern s1 = new APITesting_Lab04_RA_BuilderPattern();
        s1.step1().step2().step3("vikash");
    }

}
