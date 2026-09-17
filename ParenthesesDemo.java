import java.util.Scanner;

public class ParenthesesDemo {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        while (true) {
            System.out.print("Enter an expression (done to quit): ");
            String expression = reader.nextLine();
            if (expression.equals("done")) {
                break;
            }
            if (isValid(expression)) {
                System.out.println("Valid expression");
            } else {
                System.out.println("Invalid expression");
            }
        }
        reader.close();
    }

    public static boolean isValid(String expr) {
        ArrayStack<Character> stack = new ArrayStack<>();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (ch == '[' || ch == '{' || ch == '(') {
                stack.push(ch);
            }
            if (ch == ']' || ch == '}' || ch == ')') {
                if (stack.empty()) {
                    System.out.println("You're missing a left grouping symbol");
                    return false;
                }

                char top = stack.pop();
                if (!((ch == ']' && top == '[') || (ch == '}' && top == '{') || (ch == ')' && top == '('))) {
                    System.out.println("Mismatch between grouping symbols");
                    return false;
                }
            }
        }
        if (!stack.empty()) {
            System.out.println("Too many left grouping symbols");
            return false;
        }
        return true;
    }
}
