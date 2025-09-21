  import java .util.Scanner;
  public class Min_element {
    public static void main(String args[]){
        int i;int min;
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the array size:");
        int size=obj.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the element:");
        for(i=0;i<=size-1;i++)
        arr[i]=obj.nextInt();
        {
            min=arr[0];
            for(i=1;i<=size-1;i++)
                if(arr[i]<min){
                    min=arr[i];
                }
                System.out.println("min element:"+min);
        }
    }
}
