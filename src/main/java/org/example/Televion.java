package org.example;

public class Televion {

    private int channelNo = 0;
    private String make = "LG";

    String getMake(){
        return make;
    }

    int getChannelNo(){
        return channelNo;
    }

    void setChannelNo(int channelNo){
        if(channelNo > -1){
            this.channelNo = channelNo;
        } else {
            System.out.println("Invalid Channel Number");
        }

    }

    void setMake(String make) {
        this.make = make;
    }

    void tvInfo(){
        System.out.println("Channel: " + getChannelNo() + ", Make: " + getMake());
    }

    public static void main(String[] args) {
        Televion tele = new Televion();
        tele.setChannelNo(1);
        tele.setMake("LG");

        tele.tvInfo();
    }

}
