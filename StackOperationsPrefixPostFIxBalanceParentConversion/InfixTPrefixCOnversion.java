
public class InfixTPrefixCOnversion extends StackOperations {

    public static String reverseExp(String infixexp) {
        char[] result = new char[infixexp.length()];
        int j = 0;

        for (int i = infixexp.length() - 1; i >= 0; i--) {
            char ch = infixexp.charAt(i);

            if (ch == '{') {
                ch = '}';
            } else if (ch == '}') {
                ch = '{';
            } else if (ch == '[') {
                ch = ']';
            } else if (ch == ']') {
                ch = '[';
            } else if (ch == '(') {
                ch = ')';
            } else if (ch == ')') {
                ch = '(';
            }

            result[j++] = ch;
        }

        return new String(result);
    }

    public static String postfixExpre(String exp) {
        StringBuilder result = new StringBuilder();
        StackOperations stack = new StackOperations(exp.length());
        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);
            if (Character.isAlphabetic(ch) || Character.isDigit(ch)) {
                result.append(ch);
            } else if (ch == '{' || ch == '[' || ch == '(') {
                stack.pushElement(ch);
            } else if (ch == '}' || ch == ']' || ch == ')') {
                while (!stack.isEmpty() && stack.peekElement() != '{' && stack.peekElement() != '['
                        && stack.peekElement() != '(') {
                    result.append((char) stack.popElement());
                }
                if (!stack.isEmpty()) {
                    stack.popElement();
                }
            } else {
                while (!stack.isEmpty() && stack.peekElement() != '{' && stack.peekElement() != '['
                        && stack.peekElement() != '(' && precedence(ch) < precedence((char) stack.peekElement())) {
                    result.append((char) stack.popElement());
                }
                stack.pushElement(ch);
            }
        }
        while (!stack.isEmpty()) {
            result.append((char) stack.popElement());
        }
        return result.toString();
    }

    public static int precedence(char ch) {
        if (ch == '+' || ch == '-') {
            return 1;
        } else if (ch == '*' || ch == '/' || ch == '%') {
            return 2;
        } else {
            return 3;
        }
    }

    public static void main(String[] args) {

        String infixexp = "(A+B)*(C-D)/E";
        String reverseinfix = reverseExp(infixexp);
        System.out.println(reverseinfix);
        String postfixexp = postfixExpre(reverseinfix);
        System.out.println("Postfix Expression : " + postfixexp);
        String prefixexp = reverseExp(postfixexp);
        System.out.println("Prefix Expression  : " + prefixexp);
    }
}
