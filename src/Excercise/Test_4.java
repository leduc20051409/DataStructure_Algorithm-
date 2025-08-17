package Excercise;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Test_4 {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        HashSet<Character> set = new HashSet<>();
        int maxLength = 0;
        while (right < s.length()) {
            if (!set.contains(s.charAt(right))) {
                set.add(s.charAt(right));
                maxLength = Math.max(maxLength, right - left + 1);
                right++;
            }
            else {
                set.remove(s.charAt(left));
                left++;
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        Test_4 test = new Test_4();
        String s = "abcabcbb";
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        String input;
        do {
            input = sc.nextLine();
        }while (input.length() != length);
        int countO = 0, countN = 0, countE = 0, countZ = 0, countR = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == 'o') countO++;
            if (input.charAt(i) == 'n') countN++;
            if (input.charAt(i) == 'e') countE++;
            if (input.charAt(i) == 'z') countZ++;
            if (input.charAt(i) == 'r') countR++;
        }
        int countOne = Math.min(countO, Math.min(countN, countE));
        int countZero = Math.min(countZ, Math.min(countR, Math.min(countE, countO)));
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < countOne; i++) {
            stringBuilder.append("1 ");
        }
        for (int i = 0; i < countZero; i++) {
            stringBuilder.append("0");
        }
        System.out.println(stringBuilder.toString().trim());
    }
}
