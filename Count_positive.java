import java.util.Scanner;
class Count_positive {
    public static void main(String args[]){
        int i;int countpositive=0;int countnegative=0;int countneutral=0;
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the number of array size:");
        int size=obj.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the element of array:");
        for(i=0;i<=size-1;i++)
        arr[i]=obj.nextInt();
        {
        for(i=0;i<=size-1;i++)
        if(arr[i]>=1){
            countpositive++;
        }
        else if(arr[i]<=-1){
            countnegative++;
        }
        else{
         countneutral++;
        }
        System.out.println("positive number is:"+countpositive);
        System.out.println("negative number is:"+countnegative);
        System.out.println("neutal number is:"+countneutral);
    }
}
}
