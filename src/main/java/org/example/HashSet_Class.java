package org.example;

import java.util.Set;

public class HashSet {
    public static void main(String[] args) {
//        CREATING A SET OBJECT [RETURN ONLY UNIQUES VALUES]
        Set<String> names = new HashSet<>();

//       USING [ADD] ELEMENTS TO THE LIST
        names.add("Tolu");
        names.add("Sheyi");
        names.add("Solomon");
        names.add("Rachael");
        names.add("Remi");
        names.add("Duke");
        names.add("Sheyi");
        names.add("Donald");
        names.add("Tolu"); 

        System.out.println(names);

    }
}
