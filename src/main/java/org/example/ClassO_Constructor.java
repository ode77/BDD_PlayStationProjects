package org.example;

public class ClassO_Constructor {

    int modelYear;
    String modelName;

    public ClassO_Constructor(int modelYear, String modelName){
        this.modelYear = modelYear;
        this.modelName = modelName;


    }

    public static void main(String[] args) {
        ClassO_Constructor classO = new ClassO_Constructor(2025, "Benz");
        System.out.println(classO.modelName);
        System.out.println(classO.modelYear);
    }
}
