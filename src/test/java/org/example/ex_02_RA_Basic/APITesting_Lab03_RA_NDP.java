package org.example.ex_02_RA_Basic;

public class APITesting_Lab03_RA_NDP {
    //NoDesignPattern
    public void step1(){
        System.out.println("step1");
    }

    public void step2(){
        System.out.println("step2");
    }

    public void step3(String name){
        System.out.println("Step3");

    }
    public static void main(String[] args){
        APITesting_Lab03_RA_NDP s1 = new APITesting_Lab03_RA_NDP();

        s1.step1();
        s1.step2();
        s1.step3("Vikash");
    }
}
