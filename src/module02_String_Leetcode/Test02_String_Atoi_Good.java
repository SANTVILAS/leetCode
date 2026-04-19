package module02_String_Leetcode;

public class Test02_String_Atoi_Good {

    public static int myAtoiStringToInteger(String str) {
        str = str.trim(); // Remove leading and trailing spaces
        int n = str.length();

        if (str.isEmpty()) {
            return 0;
        }

        int i = 0;
        int sign = 1;
        long num = 0;

        // Handle sign
        if (str.charAt(i) == '-' || str.charAt(i) == '+') {
            sign = (str.charAt(i) == '-') ? -1 : 1;
            i++; // ✅ move to next character after sign
        }

        // Convert characters to integer while they are digits
        while (i < n && Character.isDigit(str.charAt(i))) {
            num = num * 10 + (str.charAt(i) - '0');

            // Handle overflow
            if (num * sign > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            } else if (num * sign < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }

            i++; // move to next digit
        }

        return (int) (num * sign);
    }

    public static void main(String[] args) {
        String s = "1337c0d3";
        int ans = myAtoiStringToInteger(s);
        System.out.println(ans); // Output: 1337
    }
}
