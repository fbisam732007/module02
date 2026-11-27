package ss8_map.protect2;

import java.util.Scanner;
import java.util.Stack;

public class DecimalToBinary {

            public static String toBinary(int n) {
        if (n == 0) {
            return "0";
        }

        Stack<Integer> stack = new Stack<>();

        while (n > 0) {
            stack.push(n % 2);
            n = n / 2;
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }

    public static String toHex(int n) {
        if (n == 0) {
            return "0";
        }

        char[] digits = "0123456789ABCDEF".toCharArray();
        Stack<Character> stack = new Stack<>();

        while (n > 0) {
            stack.push(digits[n % 16]);
            n = n / 16;
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số thập phân: ");
        int n = sc.nextInt();

        System.out.println(n + " (hệ 10) = " + toBinary(n) + " (hệ 2)");
        System.out.println(n + " (hệ 10) = " + toHex(n) + " (hệ 16)");
    }
}
