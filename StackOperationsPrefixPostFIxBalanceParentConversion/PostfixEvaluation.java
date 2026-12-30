public class PostfixEvaluation extends StackOperations {
    
    public static int postfixevaluation(String exp)
    {
        StackOperations stack = new StackOperations(exp.length());

        for(int i =0 ; i < exp.length(); i++)
        {
            char ch = exp.charAt(i);
            
            if(Character.isDigit(ch))
            {
                stack.pushElement(ch - '0');
            }
            else
            {
                //System.out.println(ch);
                int op1 = stack.popElement();
                int op2 = stack.popElement();
                int result = calculateexp(op2,op1,ch);
                stack.pushElement(result);
            }
        }
        return stack.peekElement();

    }
    public static int  calculateexp(int op1,int op2,char ch)
    {
        System.out.println(ch);
        int result=0;
        switch (ch) {
            case '+':{
                result = op1 + op2;
                break;                
            }
            case '-': {
                result = op1 - op2;
                break;  
            }
            case '*': {
                result = op1 * op2;
                break;  
            }
            case '/': {
                result = op1 / op2;
                break;  
            }
            case '%': {
                result = op1 % op2;
                break;  
            }
            
        } 
        return  result;
    }
    public static void main(String[] args) {
        
        String exp = "562+*";
        System.out.println("Postfix Evaluation : " + postfixevaluation(exp));
    }
}
