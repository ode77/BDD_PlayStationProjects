package org.example;

public class ClassJ_Arrays {
    public static void main(String[] args) {
        String[] languages = {"English", "French", "Yoruba", "Russia", "Latins", "Igbo", "Hausa", "Spanish"};
        System.out.println(languages[2]);
        System.out.println(languages[6]);

        try {
        System.out.println(languages[10]);
    }catch (Exception e){
            System.out.println(e);
        }
//     USING FOR-LOOP TO PRINTS
        for (int i = 0; i < 8; i++) {
            System.out.println(languages[i]);
        }

//        USING FOR-EACH LOOP TO PRINTS
        for (String v : languages) {
            System.out.println(v);
        }

        int[] myNum = {5, 10, 15, 20, 25};
        System.out.println(myNum[2]);
        for (int t : myNum) {
            System.out.println(t);
        }
    }
}

