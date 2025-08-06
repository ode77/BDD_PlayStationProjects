package org.example;

public class ArrayList {
    public static void main(String[] args) {
//        CREATING A LIST OBJECT
        ArrayList<String> names = new ArrayList<>();
        java.util.ArrayList<String> Car = new java.util.ArrayList<>();

//       USING [ADD] ELEMENTS TO THE LIST
        names.add("Tolu");
        names.add("Sheyi");
        names.add("Solomon");
        names.add("Rachael");
        names.add("Remi");
        names.add("Duke");
        names.add("Donald");
        names.add("Tolu");

        System.out.println(names);

//        USING INDEX [get] TO GET SPECIFIC ELEMENTS
        System.out.println(names.get(2));
        System.out.println(names.get(6));

    }
}
