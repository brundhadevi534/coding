import java.util.Scanner;
class count_zero {
    public static void main(String args[]){
        int i;int countzero=0;int countone=0;
       Scanner obj=new Scanner(System.in); 
        System.out.println("enter the size of array:");
        int size=obj.nextInt();{
        int arr[]=new int[size];
        System.out.println("enter the array element:");
        for(i=0;i<=size-1;i++)
        arr[i]=obj.nextInt();
        {
        for(i=0;i<=size-1;i++)
            if(arr[i]==0){
                countzero ++;}
                else{
                if(arr[i]==1){
                countone ++;}
                }
                 System.out.println("count of zeros:"+countzero);
                  System.out.println("count of ones:"+countone);
                }
        }
    }
}


            
