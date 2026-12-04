package ss8_map.protect3;

public class PalindromeChecker {

    public static boolean isPalindrome(String input) {
        if (input == null) return false;

        String s = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        if (s.length() <= 1) return true;

        int n = s.length();
        MyQueue<Character> queue = new MyQueue<>(n);
        MyStack<Character> stack = new MyStack<>(n);

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            queue.enqueue(c);
            stack.push(c);
        }

        while (!queue.isEmpty()) {
            if (queue.dequeue() != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[] tests = {
                "Able was I ere I saw Elba",
                "Madam",
                "Hello World",
                "12321",
                " đàn ông, máy bay, con mèo"
        };

        for (String t : tests) {
            System.out.printf("%-40s -> %s%n",
                    "\"" + t + "\"",
                    isPalindrome(t) ? "Palindrome" : "Khong phai");
        }
    }
}
