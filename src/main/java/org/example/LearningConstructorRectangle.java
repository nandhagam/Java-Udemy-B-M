package org.example;

public class LearningConstructorRectangle {

    private int length;
    private int breadth;

   LearningConstructorRectangle(){
        this.length = 0;
        this.breadth = 0;
    }

    // Even if we make a constructor private, it will become public at the time of calling
    private LearningConstructorRectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void calcArea(){
        int area = length * breadth;
        System.out.println("Area of rectangle is: " + area);
    }

    public static void main(String[] args) {
       LearningConstructorRectangle rectangle = new LearningConstructorRectangle(5, 10);
       rectangle.calcArea();
    }
}
