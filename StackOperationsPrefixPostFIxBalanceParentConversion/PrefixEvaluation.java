public class PrefixEvaluation extends StackOperations {
    
    public static int prefixevalution(String exp)
    {
        StackOperations stack = new StackOperations(exp.length());
        for(int i = exp.length() -1; i >= 0 ; i--)
        {
            char ch = exp.charAt(i);
            if(Character.isDigit(ch))
            {
                stack.pushElement(ch - '0');
            }
            else
            {
                int op1 = stack.popElement();
                int op2 = stack.popElement();
                int result = calculateexp(op1,op2,ch);
                stack.pushElement(result);
            }
        }
        return stack.peekElement();
    }
    public static int calculateexp(int op1,int op2,char ch)
    {
        int result = 0;
        switch (ch) {
            case '+':{
                result = op1 + op2;
                break;
            }
            case '-':{
                result = op1 - op2;
                break;
            }
            case '*':{
                result = op1 * op2;
                break;
            }
            case '/':{
                result = op1 / op2;
                break;
            }
            case '%':{
                result = op1 % op2;
                break;
            }    
        }
        return  result;
    }
    public static void main(String[] args) {
        
        String exp = "-+*562/842";
        System.out.println("Prefix Evaluation : " + prefixevalution(exp));
    }
}
