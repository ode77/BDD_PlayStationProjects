package org.example;

public class ClassN_Constructor {

    int x;

    public ClassN_Constructor(int y){
        x = y;
    }

    public static void main(String[] args) {
        ClassN_Constructor myObj = new ClassN_Constructor(10);
        System.out.println(myObj.x);
    }
}
