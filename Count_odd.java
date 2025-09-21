import java.util.Scanner;
class Count_odd {
    public static void main(String args[]){
        int i;int counteven=0;int countodd=0;
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the size of array:");
        int size=obj.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the array element:");
        for(i=0;i<=size-1;i++)
        arr[i]=obj.nextInt();
        {
            for(i=0;i<=size-1;i++)
            if(arr[i]%2==0){
                counteven++;
            }
            else{
                countodd++;
            }
             System.out.println("count of even number:"+counteven);
            System.out.println("count of odd number:"+countodd);
        }

    }
}
