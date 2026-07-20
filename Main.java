import java.util.Scanner;
import java.util.Stack;

public class Main {

    public static int countP(String s) {

        Stack<Integer> ss = new Stack<>();
        ss.push(-1);

        int max_length = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                ss.push(i);
            } 
            else {
                ss.pop();
                if (ss.isEmpty()) {
                    ss.push(i);
                } else {
                    max_length = Math.max(max_length, i - ss.peek());
                }
            }
        }

        return max_length;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string : ");
        String s = sc.nextLine();

        System.out.println("Longest Valid Parentheses Length is= " + countP(s));

        sc.close();
    }
}
