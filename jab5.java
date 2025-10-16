import java.util.Scanner;
public class jab5{
    public static void bubble(int[] arr){
        int n = arr.length;
        boolean swapped;
        int comparisionCount=0;
        int swapCount=0;
        for(int i=0;i<n-1;i++){
            swapped =false;
            for(int j=0;j<n-1-i;j++){
                comparisionCount++;
                if(arr[j]>arr[j+1]){
                    int a = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=a;
                    swapped =true;
                    swapCount++;
                }
            }
            System.out.println("dry run per iteration "+i);
                for(int k=0;k<n;k++){
                    System.out.print(arr[k]+" ");
                }
        }
        System.out.println("sorted array: ");
        for(int num:arr){
            System.out.print(num+" ");
        }

        System.out.println("total comparision: "+comparisionCount);
        System.out.println("total swaps: "+swapCount);
    }
    public static void main(String[] args) {
        long starttime1=System.currentTimeMillis();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of an array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter"+n+" number");
        for(int i = 0; i< n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("you entered: ");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
        long endTime1= System.currentTimeMillis();
        long timeUnsorted = endTime1-starttime1;
        System.out.println(timeUnsorted+"ms unsorted");

        
        long start2=System.currentTimeMillis();
        bubble(arr);
        long end2 = System.currentTimeMillis();
        long timeSorted = end2-start2;
        System.out.println(timeSorted+"ms sorted");

        // System.out.println();
        // System.out.println("time elapsed "+timeelapsed1+"milisecond");
        // System.out.println();

        // long endTime= System.currentTimeMillis();
        // long timeelapsed=endTime-starttime;
        // System.out.println();
        // System.out.println("time elapsed "+timeelapsed+"milisecond");
    } 

        
}
