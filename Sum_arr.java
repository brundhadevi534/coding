import java.util.Scanner;
public class Sum_arr {
    public static void main(String args[]){
        int i;int sum=0;int a;
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the size of array:");
        int size=obj.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the element:");
        for(i=0;i<=size-1;i++)
        arr[i]=obj.nextInt();
        {
            for(i=0;i<=size-1;i++){
            a=arr[i];
            sum=sum+a;
            }
         System.out.println("sum of array:"+sum);
        }
    }
}
