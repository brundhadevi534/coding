import java.util.Scanner;
public class Max_element {
    public static void main(String args[]){
        int i;
    Scanner obj=new Scanner(System.in);
    System.out.println("enter the array size:");
    int size=obj.nextInt();
    int[] arr=new int[size];
    System.out.println("enter  the array element:");
    for(i=0;i<=size-1;i++)
    arr[i]=obj.nextInt();{
        int max=arr[0];
        for(i=1;i<=size-1;i++)
        if(arr[i]>max){
            max=arr[i];
        }
        System.out.println("maximum num:"+max);
}
}
}
