
public class InfixPostfixCOnversion  extends  StackOperations{

    public static String infixoPrefix(String exp)
    {
        StringBuilder result = new StringBuilder();
        StackOperations stack = new StackOperations(exp.length());
        for(int i =0 ; i< exp.length() ; i++)
        {
            char ch = exp.charAt(i);
            if(Character.isAlphabetic(ch) || Character.isDigit(ch))
            {
                result.append(ch);
            }
            else if (ch == '{' || ch == '[' || ch == '(')
            {
                stack.pushElement(ch);
            }
            else if (ch == '}' || ch == ']' || ch == ')')
            {
                while(!stack.isEmpty() && stack.peekElement() != '{' && stack.peekElement() != '[' && stack.peekElement() != '(')
                {
                    result.append((char)stack.popElement());
                }
                if(!stack.isEmpty())
                {
                    stack.popElement();
                }
            }
            else
            {
                while(!stack.isEmpty() && predecence(ch) <= predecence((char)stack.peekElement()) && stack.peekElement() != '{' && stack.peekElement() != '[' && stack.peekElement() != '(' )
                {
                    result.append((char)stack.popElement());
                }
                stack.pushElement(ch);
            }
        }
        while(!stack.isEmpty())
        {
             result.append((char)stack.popElement());
        }
        return result.toString();
    }
    public static int predecence(char ch)
    {
        if(ch == '+' || ch == '-')
        {
            return 1;
        }
        else if(ch == '*' || ch == '/' || ch == '%' )
        {
            return 2;
        }
        else 
        {
            return 3;
        }
    }
    public static void main(String[] args) {
        
        String exp = "A+B*(C^D-E)^(F+G*H)-I";
        String postfixexp = infixoPrefix(exp);
        System.out.println("Post Fix Expression : " + postfixexp);
    }
}
