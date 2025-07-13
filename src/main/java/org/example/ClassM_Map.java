package org.example;

import java.util.HashMap;
import java.util.Map;
// JAVA COLLECTIONS [LIST] [SET] AND [MAP]
public class ClassM_Map {
    public static void main(String[] args) {
//        CREATING A MAP OBJECT
        Map<Integer, String> names = new HashMap<>();

//       USING [PUT] ELEMENTS TO THE ADD TO MAP
        names.put(1, "Kunle");
        names.put(2, "Sheyi");
        names.put(3, "Solomon");
        names.put(4, "Rachael");
        names.put(5, "Remi");
        names.put(7, "Duke");
        names.put(9, "Sheyi");
        names.put(11,"Donald");
        names.put(13, "Tolu");

//        USING FOR LOOP TO GET THE KEYS AND VALUE
        for (Map.Entry m : names.entrySet()){
            System.out.println(m.getKey() + " " + m.getValue());
        }

    }
}
