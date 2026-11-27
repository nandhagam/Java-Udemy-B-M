package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Television myTv = new Television();
        myTv.setChannelNo(4);
        myTv.setMake("Samsung");

        myTv.tvInfo();

    }
}