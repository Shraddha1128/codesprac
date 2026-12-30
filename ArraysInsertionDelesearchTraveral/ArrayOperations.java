import java.util.Scanner;

public class ArrayOperations
{
    public static void  insertelement(int[] arr, int element,int index)
    {
        int i;
        for( i =arr.length-1 ; i> index ; i-- )
        {
            arr[i] = arr[i-1];
        }
        arr[i] = element;
    }
    public static void deleteelement(int[] arr, int element)
    {
        int index=0;
        for(int i =0; i<arr.length; i++)
        {
            if(arr[i] == element)
            {
                index = i;
                break;
            }
        }
        for(int i = index; i < arr.length-1 ; i++)
        {
            arr[i] = arr[i+1];
        }
        arr[arr.length-1] = 0;

    }
    public static void main(String[] args)
    {
        int[] arr = {2,3,4,5,6};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Element to Add : ");
        int element = sc.nextInt();
        System.out.println("Enter Index to Add : ");
        int index = sc.nextInt();
        insertelement(arr,element,index);
        System.out.println("Print Array : ");
        for(int i =0 ; i< arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
        
        System.out.println("Enter Element to Delete : ");
        int elementd = sc.nextInt();
        deleteelement(arr,elementd);
        System.out.println("Print Array : ");
        for(int i =0 ; i< arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
        sc.close();

    }
}