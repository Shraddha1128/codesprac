public class BracketParenthesis extends StackOperations {

    public static boolean isBalanced(String exp) {
        StackOperations stack = new StackOperations(exp.length());
        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);
            if (ch == '{' || ch == '[' || ch == '(') {
                stack.pushElement(ch);
            } else if (ch == '}' || ch == ']' || ch == ')') {
                char open = (char) stack.popElement();
                if (!isCheckPairs(open, ch)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static boolean isCheckPairs(char open, char close) {
        return (open == '{' && close == '}') || (open == '[' && close == ']') || (open == '(' && close == ')');
    }

    public static void main(String[] args) {

        String exp = "{[({})]}";
        if (isBalanced(exp)) {
            System.out.println("Expression is Balanced");
        } else {
            System.out.println("Expression is not Balanced");
        }
    }
}
