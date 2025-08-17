package Excercise;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       StringBuilder n = new StringBuilder("eeeeeeeeaeeeeeeaaeeaeeeeaaaaaaa");
       StringBuilder t = new StringBuilder("eeeeeeeeaeeeeeeaaeeaeeeeaaaaaaa");
       int count = 0;
       boolean flag = true;
       for (int i = 0; i < n.length(); i++) {
           if(n.charAt(i) != t.charAt(i)) {
               flag = false;
               break;
           }
       }
        System.out.println(flag);
    }
}
