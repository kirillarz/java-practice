package org.example;

import java.util.Arrays;

public class TestClass {
    static void main () {
        String[] text = new String[10];
        String input = "wdwadwfefesfsefsfes";

        for (int i=0; i< text.length; i++) {
            text[i] = input.charAt(i*2) + ""; input[i*2]

        }


        System.out.println(Arrays.toString(text));
    }

}
